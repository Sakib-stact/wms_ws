package com.wms.setup.infrastructure.adapter.inbound.rest.dto.app;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AppCreateRequest {

    @NotBlank(message = "App code is required")
    @Size(max = 10, message = "App code must not exceed 10 characters")
    private String appCode;

    @Size(max = 150, message = "App label must not exceed 150 characters")
    private String appLabel;

    @Size(max = 2, message = "App type must not exceed 2 characters")
    private String appType;

    @Size(max = 50, message = "Targeted platform must not exceed 50 characters")
    private String targetedPlatform;

    @Size(max = 10, message = "Version code must not exceed 10 characters")
    private String versionCode;

    private Integer versionSlNo;

    @Size(max = 1, message = "Last update type must not exceed 1 characters")
    private String lastUpdateType;
}