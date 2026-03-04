package com.wms.setup.infrastructure.adapter.inbound.rest.mapper;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.app.AppCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.app.AppResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.app.AppUpdateRequest;
import com.wms.setup.infrastructure.adapter.outbound.persistence.app.entity.AppEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface AppMapper {


    @Mapping(target = "appId", ignore = true)
    @Mapping(target = "isActive", constant = "1")
    AppEntity toEntity(AppCreateRequest request);

    AppResponse toResponse(AppEntity entity);

    @Mapping(target = "appId", ignore = true)
    @Mapping(target = "appCode", ignore = true)
    @Mapping(target = "isActive", ignore = true)
    void updateEntity(AppUpdateRequest request, @MappingTarget AppEntity entity);
}
