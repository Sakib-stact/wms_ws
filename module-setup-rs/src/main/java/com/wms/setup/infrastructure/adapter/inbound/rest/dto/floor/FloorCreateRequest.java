package com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record FloorCreateRequest(

        @Size(max = 150, message = "Floor name must not exceed 150 characters")
        String floorName,

        Double floorLength,
        Double floorWidth,
        Double floorHeight,
        Double floorArea,

        @Min(value = 0, message = "Number of rooms must be 0 or more")
        Integer numberOfRooms,

        int isActive,

        @NotNull(message = "Building ID is required")
        Long buildingId
) {}