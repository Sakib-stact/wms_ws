package com.wms.setup.infrastructure.adapter.inbound.rest.dto.room;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RoomCreateRequest(

        @NotNull(message = "Floor ID is required")
        Long floorId,

        @NotNull(message = "Building ID is required")
        Long buildingId,

        @Size(max = 150, message = "Room name must not exceed 150 characters")
        String roomName,
        Double roomLength,
        Double roomWidth,
        Double roomHeight,
        Double usableArea,
        Integer numberOfZones
) {}