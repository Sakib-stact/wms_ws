package com.wms.setup.infrastructure.adapter.inbound.rest.mapper;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.building.BuildingCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.building.BuildingResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.building.BuildingUpdateRequest;
import com.wms.setup.infrastructure.adapter.outbound.persistence.building.entity.BuildingEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface BuildingMapper {

    @Mapping(target = "id", ignore = true)
    BuildingEntity toEntity(BuildingCreateRequest request);

    @Mapping(target = "buildingId", source = "id")
    BuildingResponse toResponse(BuildingEntity entity);

    @Mapping(target = "id", ignore = true)
    void updateEntity(BuildingUpdateRequest request, @MappingTarget BuildingEntity entity);
}
