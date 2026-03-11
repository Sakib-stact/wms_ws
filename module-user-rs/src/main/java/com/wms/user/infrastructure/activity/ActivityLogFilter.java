package com.wms.user.infrastructure.activity;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.wms.user.infrastructure.kafka.ActivityLogEvent;
import com.wms.user.infrastructure.kafka.KafkaTopics;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * Intercepts every HTTP request and publishes an ActivityLogEvent
 * to Kafka topic "wms.activity.log" as a JSON string.
 *
 * Uses StringSerializer on the Kafka producer (no deprecated Spring
 * JsonSerializer). ObjectMapper serializes the event to JSON before sending.
 */
@Component
@Slf4j
@RequiredArgsConstructor
@ConditionalOnProperty(name = "spring.kafka.enabled", havingValue = "true", matchIfMissing = false)
public class ActivityLogFilter extends OncePerRequestFilter {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        if (shouldSkip(request.getRequestURI())) {
            filterChain.doFilter(request, response);
            return;
        }

        ContentCachingRequestWrapper  wrappedRequest  = new ContentCachingRequestWrapper(request, 20_000);
        ContentCachingResponseWrapper wrappedResponse = new ContentCachingResponseWrapper(response);

        try {
            filterChain.doFilter(wrappedRequest, wrappedResponse);
        } finally {
            try {
                publishActivityLog(wrappedRequest, wrappedResponse);
            } catch (Exception e) {
                log.error("Failed to publish activity log to Kafka", e);
            }
            wrappedResponse.copyBodyToResponse();
        }
    }

    private void publishActivityLog(ContentCachingRequestWrapper  request,
                                    ContentCachingResponseWrapper response) {
        try {
            Long    userId    = null;
            Integer companyId = null;

            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth != null && auth.getPrincipal() instanceof Jwt jwt) {
                userId    = jwt.getClaim("id");
                Long cid  = jwt.getClaim("companyId");
                companyId = (cid != null) ? cid.intValue() : null;
            }

            ActivityLogEvent event = ActivityLogEvent.builder()
                    .userId(userId)
                    .companyId(companyId)
                    .method(request.getMethod())
                    .uri(request.getRequestURI())
                    .queryString(request.getQueryString())
                    .requestBody(readBody(request.getContentAsByteArray()))
                    .statusCode(response.getStatus())
                    .responseBody(readBody(response.getContentAsByteArray()))
                    .ipAddress(resolveClientIp(request))
                    .userAgent(request.getHeader("User-Agent"))
                    .sourceService("user-ws")
                    .build();

            // Serialize to JSON string — no deprecated Spring JsonSerializer needed
            String payload = objectMapper.writeValueAsString(event);

            // Partition key = companyId — guarantees ordered delivery per company
            // which is critical for the blockchain hash chain in audit-ws
            String partitionKey = companyId != null ? companyId.toString() : "unknown";

            kafkaTemplate.send(KafkaTopics.ACTIVITY_LOG, partitionKey, payload)
                    .whenComplete((result, ex) -> {
                        if (ex != null) {
                            log.warn("Could not publish activity log [uri={}]: {}",
                                    event.getUri(), ex.getMessage());
                        } else {
                            log.debug("Activity log published [topic={}, partition={}, offset={}]",
                                    result.getRecordMetadata().topic(),
                                    result.getRecordMetadata().partition(),
                                    result.getRecordMetadata().offset());
                        }
                    });

        } catch (Exception e) {
            log.warn("Failed to build/send activity log event: {}", e.getMessage());
        }
    }

    private boolean shouldSkip(String uri) {
        return uri.startsWith("/actuator")    ||
                uri.startsWith("/swagger")     ||
                uri.startsWith("/v3/api-docs") ||
                uri.startsWith("/oauth2/token");
    }

    private String readBody(byte[] content) {
        if (content == null || content.length == 0) return null;
        if (content.length > 10_000) return "[Body too large: " + content.length + " bytes]";
        return new String(content, StandardCharsets.UTF_8);
    }

    private String resolveClientIp(HttpServletRequest request) {
        String xff = request.getHeader("X-Forwarded-For");
        if (xff != null && !xff.isBlank()) return xff.split(",")[0].trim();
        String xri = request.getHeader("X-Real-IP");
        if (xri != null && !xri.isBlank()) return xri;
        return request.getRemoteAddr();
    }
}