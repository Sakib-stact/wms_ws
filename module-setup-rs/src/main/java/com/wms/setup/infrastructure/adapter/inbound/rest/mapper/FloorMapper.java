package com.wms.setup.infrastructure.adapter.inbound.rest.mapper;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor.FloorCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor.FloorResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor.FloorUpdateRequest;
import com.wms.setup.infrastructure.adapter.outbound.persistence.floor.entity.FloorEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface FloorMapper {

    @Mapping(target = "floorId", ignore = true)
    @Mapping(target = "floorCode", ignore = true)
    @Mapping(target = "building", ignore = true)
    FloorEntity toEntity(FloorCreateRequest request);

    @Mapping(target = "buildingId", source = "building.id")
    @Mapping(target = "buildingCode", source = "building.buildingCode")
    @Mapping(target = "buildingName", source = "building.buildingName")
    @Mapping(target = "numberOfFloors", source = "building.numberOfFloors")
    FloorResponse toResponse(FloorEntity entity);

    @Mapping(target = "floorId", ignore = true)
    @Mapping(target = "floorCode", ignore = true)
    @Mapping(target = "building", ignore = true)
    void updateEntity(FloorUpdateRequest request, @MappingTarget FloorEntity entity);
}

