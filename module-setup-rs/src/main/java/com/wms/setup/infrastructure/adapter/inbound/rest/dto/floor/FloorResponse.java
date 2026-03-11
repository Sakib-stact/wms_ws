package com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor;

import java.time.Instant;

public record FloorResponse(
        Long floorId,
        String floorCode,
        String floorName,
        Integer numberOfRooms,
        Integer isActive,
        Long buildingId,
        String buildingName,
        Long entryBy,
        Instant createdAt
) {}
