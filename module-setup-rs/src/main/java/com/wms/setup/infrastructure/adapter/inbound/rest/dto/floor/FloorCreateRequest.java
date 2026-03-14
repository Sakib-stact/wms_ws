package com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record FloorCreateRequest(

        @NotNull(message = "Building ID is required")
        Long buildingId,
        List<FloorItemRequest> floors

) {}