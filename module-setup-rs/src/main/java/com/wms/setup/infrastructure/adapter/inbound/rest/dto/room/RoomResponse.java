package com.wms.setup.infrastructure.adapter.inbound.rest.dto.room;

import java.time.Instant;

public record RoomResponse(
        Long roomId,
        String roomCode,
        String roomName,
        Integer numberOfRooms,
        Long floorId,
        String floorName,
        Integer isActive,
        Long entryBy,
        Instant createdAt
) {}