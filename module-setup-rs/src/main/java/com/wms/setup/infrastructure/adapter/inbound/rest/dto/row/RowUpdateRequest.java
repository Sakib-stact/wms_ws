package com.wms.setup.infrastructure.adapter.inbound.rest.dto.row;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RowUpdateRequest(
        @NotNull(message = "Zone ID is required")
        Long roomId,
        @Size(max = 100, message = "Row name must not exceed 100 characters")
        String rowName,
        String rowCode,
        Integer numberOfBays
) {}
