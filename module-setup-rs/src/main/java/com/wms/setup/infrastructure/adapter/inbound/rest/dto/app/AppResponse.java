package com.wms.setup.infrastructure.adapter.inbound.rest.dto.app;

public record AppResponse(
        Long appId,
        String appCode,
        String appLabel,
        String appType,
        String targetedPlatform,
        String versionCode,
        Integer versionSlNo,
        String lastUpdateType
) {}