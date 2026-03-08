package com.wms.setup.infrastructure.adapter.inbound.rest.dto.building;

import java.time.Instant;

public record BuildingResponse(
        Long buildingId,
        String buildingCode,
        String buildingName,
        Integer numberOfFloors,
        Integer isActive,

        // audit fields from AuditableJpaEntity
        Long entryBy,
        Instant createdAt
) {}
