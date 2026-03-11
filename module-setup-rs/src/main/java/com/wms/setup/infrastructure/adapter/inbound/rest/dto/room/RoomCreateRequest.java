package com.wms.setup.infrastructure.adapter.inbound.rest.dto.room;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record RoomCreateRequest(

        @NotNull(message = "Floor ID is required")
        Long floorId,
        List<RoomItemRequest> rooms
) {}