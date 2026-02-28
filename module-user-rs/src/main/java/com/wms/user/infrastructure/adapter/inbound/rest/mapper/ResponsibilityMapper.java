package com.wms.user.infrastructure.adapter.inbound.rest.mapper;

import com.wms.user.infrastructure.adapter.inbound.rest.dto.responsibility.ResponsibilityCreateRequest;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.responsibility.ResponsibilityResponse;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.responsibility.ResponsibilityUpdateRequest;
import com.wms.user.infrastructure.adapter.outbound.persistence.responsibility.entity.ResponsibilityEntity;
import org.mapstruct.*;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface ResponsibilityMapper {


    @Mapping(target = "resId",        ignore = true)
    @Mapping(target = "designation",  ignore = true)  // Service এ set করবে
//    @Mapping(target = "companyId",    ignore = true)
    @Mapping(target = "isActive",     ignore = true)
    @Mapping(target = "appId",        ignore = true)
//    @Mapping(target = "departmentId", ignore = true)
    @Mapping(target = "entryBy",      ignore = true)
    @Mapping(target = "createdAt",    ignore = true)
    @Mapping(target = "lastUpdateBy",  ignore = true)
    @Mapping(target = "lastUpdatedAt", ignore = true)
    ResponsibilityEntity toEntity(ResponsibilityCreateRequest request);


    @Mapping(target = "designationId", source = "designation.designationId")
    @Mapping(target = "desigName",     source = "designation.desigName")
    ResponsibilityResponse toResponse(ResponsibilityEntity entity);

    @Mapping(target = "resId",        ignore = true)
    @Mapping(target = "designation",  ignore = true)  // Service এ handle করবে
//    @Mapping(target = "companyId",    ignore = true)
    @Mapping(target = "isActive",     ignore = true)
    @Mapping(target = "appId",        ignore = true)
//    @Mapping(target = "departmentId", ignore = true)
    @Mapping(target = "entryBy",      ignore = true)
    @Mapping(target = "createdAt",    ignore = true)
    @Mapping(target = "lastUpdateBy",  ignore = true)
    @Mapping(target = "lastUpdatedAt", ignore = true)
    void updateEntity(ResponsibilityUpdateRequest request, @MappingTarget ResponsibilityEntity entity);
}