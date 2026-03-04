package com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor;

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
        Long buildingId
) {}
