package com.wms.setup.infrastructure.adapter.inbound.rest.mapper;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.Zone.ZoneCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.Zone.ZoneResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.Zone.ZoneUpdateRequest;
import com.wms.setup.infrastructure.adapter.outbound.persistence.zone.entity.ZoneEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ZoneMapper {

    @Mapping(target = "zoneId", ignore = true)
    @Mapping(target = "isActive", constant = "1")
    @Mapping(target = "room", ignore = true)
    ZoneEntity toEntity(ZoneCreateRequest request);

    @Mapping(target = "roomId", source = "room.roomId")
    @Mapping(target = "roomCode", source = "room.roomCode")
    ZoneResponse toResponse(ZoneEntity entity);

    @Mapping(target = "zoneId", ignore = true)
    @Mapping(target = "zoneCode", ignore = true)
    @Mapping(target = "room", ignore = true)
    void updateEntity(ZoneUpdateRequest request, @MappingTarget ZoneEntity entity);

}
