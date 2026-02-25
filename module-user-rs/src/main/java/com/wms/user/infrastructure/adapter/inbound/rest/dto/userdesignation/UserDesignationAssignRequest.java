package com.wms.user.infrastructure.adapter.inbound.rest.dto.userdesignation;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserDesignationAssignRequest {
    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Designation ID is required")
    private Long desigId;
}