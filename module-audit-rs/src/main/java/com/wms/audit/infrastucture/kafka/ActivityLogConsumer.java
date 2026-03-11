package com.wms.audit.infrastucture.kafka;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import tools.jackson.databind.ObjectMapper;
import com.wms.audit.application.service.ActivityLogService;
import com.wms.audit.infrastucture.adapter.inbound.rest.dto.ActivityLogRequest;
import com.wms.audit.infrastucture.kafka.dto.ActivityLogEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
@ConditionalOnProperty(name = "spring.kafka.enabled", havingValue = "true", matchIfMissing = false)
public class ActivityLogConsumer {

    private final ActivityLogService activityLogService;

    @KafkaListener(
            topics = "wms.activity.log",
            groupId = "${spring.kafka.consumer.group-id}",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consume(
            @Payload String payload,
            @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
            @Header(KafkaHeaders.OFFSET) long offset,
            Acknowledgment ack) {

        try {
            ObjectMapper mapper = new ObjectMapper();
            ActivityLogEvent event = mapper.readValue(payload, ActivityLogEvent.class);

            log.debug("Received activity log [source={}, uri={}, partition={}, offset={}]",
                    event.getSourceService(), event.getUri(), partition, offset);

            ActivityLogRequest request = new ActivityLogRequest();
            request.setUserId(event.getUserId());
            request.setCompanyId(event.getCompanyId());
            request.setMethod(event.getMethod());
            request.setUri(event.getUri());
            request.setQueryString(event.getQueryString());
            request.setRequestBody(event.getRequestBody());
            request.setStatusCode(event.getStatusCode());
            request.setResponseBody(event.getResponseBody());
            request.setIpAddress(event.getIpAddress());
            request.setUserAgent(event.getUserAgent());

            activityLogService.log(request);
            ack.acknowledge();

        } catch (Exception e) {
            log.error("Failed to process activity log event [partition={}, offset={}]: {}",
                    partition, offset, e.getMessage(), e);
        }
    }
}
