package com.wms.user.infrastructure.kafka;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ActivityLogEvent {

    private Long userId;
    private Integer companyId;
    private String method;
    private String uri;
    private String queryString;
    private String requestBody;
    private Integer statusCode;
    private String responseBody;
    private String ipAddress;
    private String userAgent;
    private String sourceService;
}