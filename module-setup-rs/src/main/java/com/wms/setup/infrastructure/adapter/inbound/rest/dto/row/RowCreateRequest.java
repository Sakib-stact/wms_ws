package com.wms.setup.infrastructure.adapter.inbound.rest.dto.row;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RowCreateRequest(

        @NotNull(message = "Zone ID is required")
        Long zoneId,

        @NotNull(message = "Row name is required")
        @Size(max = 100, message = "Row name must not exceed 100 characters")
        String rowName,

        @NotNull(message = "Row code is required")
        String rowCode,

        Integer numberOfBays
) {}
