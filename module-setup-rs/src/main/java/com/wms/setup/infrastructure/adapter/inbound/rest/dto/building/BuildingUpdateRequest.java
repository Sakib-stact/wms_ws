package com.wms.setup.infrastructure.adapter.inbound.rest.dto.building;

import jakarta.validation.constraints.Size;

public record BuildingUpdateRequest(

        @Size(max = 10, message = "Building code must not exceed 10 characters")
        String buildingCode,

        @Size(max = 150, message = "Building name must not exceed 150 characters")
        String buildingName,

        Integer numberOfFloors,

        int isActive
) {}
