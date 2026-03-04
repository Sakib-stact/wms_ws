package com.wms.setup.infrastructure.adapter.inbound.rest.dto.room;

public record RoomResponse(
        Long roomId,
        String roomCode,
        String roomName,
        Double roomLength,
        Double roomWidth,
        Double roomHeight,
        Double usableArea,
        Long floorId,
        String floorCode,
        String floorName,
        Integer isActive
) {}