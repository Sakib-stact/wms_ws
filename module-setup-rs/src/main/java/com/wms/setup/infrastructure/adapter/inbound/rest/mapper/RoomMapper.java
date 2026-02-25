package com.wms.setup.infrastructure.adapter.inbound.rest.mapper;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.room.RoomCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.room.RoomResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.room.RoomUpdateRequest;
import com.wms.setup.infrastructure.adapter.outbound.persistence.room.entity.RoomEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface RoomMapper {

    // Create mapping (Request → Entity)
    @Mapping(target = "roomId", ignore = true)      // auto-generated
    @Mapping(target = "isActive", constant = "1")   // default value
    RoomEntity toEntity(RoomCreateRequest request);

    // Entity → Response
    RoomResponse toResponse(RoomEntity entity);

    // Update existing entity
    @Mapping(target = "roomId", ignore = true)
    void updateEntity(RoomUpdateRequest request, @MappingTarget RoomEntity entity);

}

