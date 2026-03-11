package com.wms.setup.infrastructure.adapter.inbound.rest.dto.row;

public record RowResponse(
        Long rowId,
        String rowCode,
        String rowName,
        Long zoneId,
        String zoneCode,
        String zoneName,
        Integer isActive
) {}
