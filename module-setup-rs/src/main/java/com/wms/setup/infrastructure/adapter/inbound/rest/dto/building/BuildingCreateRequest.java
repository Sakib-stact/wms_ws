package com.wms.setup.infrastructure.adapter.inbound.rest.dto.building;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record BuildingCreateRequest(

        @NotBlank(message = "Building code is required")
        @Size(max = 10, message = "Building code must not exceed 10 characters")
        String buildingCode,

        @NotBlank(message = "Building name is required")
        @Size(max = 150, message = "Building name must not exceed 150 characters")
        String buildingName,

        Integer numberOfFloors,

        int isActive
) {}