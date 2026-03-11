package com.wms.setup.infrastructure.adapter.inbound.rest.mapper;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.room.RoomCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.room.RoomResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.room.RoomUpdateRequest;
import com.wms.setup.infrastructure.adapter.outbound.persistence.room.entity.RoomEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.BeanMapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface RoomMapper {

    @Mapping(target = "roomId", ignore = true)
    @Mapping(target = "roomCode", ignore = true)
    @Mapping(target = "floor", ignore = true)
    @Mapping(target = "building", ignore = true)
    RoomEntity toEntity(RoomCreateRequest request);

    @Mapping(target = "floorId", source = "floor.floorId")
    @Mapping(target = "floorCode", source = "floor.floorCode")
    @Mapping(target = "floorName", source = "floor.floorName")

    @Mapping(target = "buildingId", source = "building.id")
    @Mapping(target = "buildingCode", source = "building.buildingCode")
    @Mapping(target = "buildingName", source = "building.buildingName")
    @Mapping(target = "numberOfFloors", source = "building.numberOfFloors")

    RoomResponse toResponse(RoomEntity entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "roomId", ignore = true)
    @Mapping(target = "roomCode", ignore = true)
    @Mapping(target = "floor", ignore = true)
    @Mapping(target = "building", ignore = true)
    void updateEntity(RoomUpdateRequest request, @MappingTarget RoomEntity entity);
}