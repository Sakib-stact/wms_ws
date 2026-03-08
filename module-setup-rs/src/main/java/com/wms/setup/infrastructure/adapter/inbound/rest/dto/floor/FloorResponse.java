package com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor;

import java.time.Instant;

public record FloorResponse(
        Long floorId,
        String floorCode,
        String floorName,
        Double floorLength,
        Double floorWidth,
        Double floorHeight,
        Double floorArea,
        Integer numberOfRooms,
        Integer isActive,
        Long buildingId,

        String buildingCode,
        String buildingName,
        Integer numberOfFloors,

        Long entryBy,
        Instant createdAt
) {}
