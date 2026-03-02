package com.wms.warehouse.infrastructure.activity;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * Filter to capture all HTTP requests and log them as activity logs
 * with blockchain-based tamper-proofing.
 */
@Component
public class ActivityLogFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (shouldSkip(uri)) {
            filterChain.doFilter(request, response);
            return;
        }

        ContentCachingRequestWrapper wrappedRequest = new ContentCachingRequestWrapper(request, 20000);
        ContentCachingResponseWrapper wrappedResponse = new ContentCachingResponseWrapper(response);

        try {
            filterChain.doFilter(wrappedRequest, wrappedResponse);
        } finally {
            try {
                logActivity(wrappedRequest, wrappedResponse);
            } catch (Exception e) {
                logger.error("Failed to log activity", e);
            }
            wrappedResponse.copyBodyToResponse();
        }
    }

    private boolean shouldSkip(String uri) {
        return uri.startsWith("/actuator") ||
               uri.startsWith("/swagger") ||
               uri.startsWith("/v3/api-docs") ||
               uri.startsWith("/oauth2/token");
    }

    private void logActivity(ContentCachingRequestWrapper request, ContentCachingResponseWrapper response) {
        String method = request.getMethod();
        String requestUri = request.getRequestURI();
        String queryString = request.getQueryString();
        String requestBody = getRequestBody(request);
        Integer statusCode = response.getStatus();
        String responseBody = getResponseBody(response);
        String ipAddress = getClientIpAddress(request);
        String userAgent = request.getHeader("User-Agent");

      //Call Audit Service
    }

    private String getRequestBody(ContentCachingRequestWrapper request) {
        byte[] content = request.getContentAsByteArray();
        if (content.length > 0) {
            // Limit request body size to prevent huge logs (e.g., file uploads)
            int maxSize = 10000; // 10KB limit
            if (content.length > maxSize) {
                return "[Request body too large: " + content.length + " bytes]";
            }
            return new String(content, StandardCharsets.UTF_8);
        }
        return null;
    }

    private String getResponseBody(ContentCachingResponseWrapper response) {
        byte[] content = response.getContentAsByteArray();
        if (content.length > 0) {
            int maxSize = 10000; // 10KB limit
            if (content.length > maxSize) {
                return "[Response body too large: " + content.length + " bytes]";
            }
            return new String(content, StandardCharsets.UTF_8);
        }
        return null;
    }

    private String getClientIpAddress(HttpServletRequest request) {
        String xForwardedFor = request.getHeader("X-Forwarded-For");
        if (xForwardedFor != null && !xForwardedFor.isEmpty()) {
            return xForwardedFor.split(",")[0].trim();
        }
        String xRealIp = request.getHeader("X-Real-IP");
        if (xRealIp != null && !xRealIp.isEmpty()) {
            return xRealIp;
        }
        return request.getRemoteAddr();
    }
}

