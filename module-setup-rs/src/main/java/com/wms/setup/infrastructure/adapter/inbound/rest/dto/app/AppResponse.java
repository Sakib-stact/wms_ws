package com.wms.setup.infrastructure.adapter.inbound.rest.dto.app;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AppResponse {

    private Long appId;
    private String appCode;
    private String appLabel;
    private String appType;
    private String targetedPlatform;
    private String versionCode;
    private Integer versionSlNo;
    private String lastUpdateType;
}