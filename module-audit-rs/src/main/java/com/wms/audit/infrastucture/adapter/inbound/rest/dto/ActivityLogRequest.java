package com.wms.audit.infrastucture.adapter.inbound.rest.dto;

import lombok.Data;

@Data
public class ActivityLogRequest {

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
}