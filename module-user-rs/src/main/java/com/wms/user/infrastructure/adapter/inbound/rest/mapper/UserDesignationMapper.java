package com.wms.user.infrastructure.adapter.inbound.rest.mapper;

import com.wms.user.infrastructure.adapter.inbound.rest.dto.userdesignation.UserDesignationResponse;
import com.wms.user.infrastructure.adapter.outbound.persistence.designation.entity.UserDesignationEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserDesignationMapper {

    @Mapping(target = "userDesigId",    source = "userDesigId")
    @Mapping(target = "userId",         source = "user.userId")
    @Mapping(target = "userName",       source = "user.userName")
    @Mapping(target = "designationId",  source = "designation.designationId")
    @Mapping(target = "desigName",      source = "designation.desigName")
    @Mapping(target = "isActive",       source = "isActive")
    @Mapping(target = "entryBy",        source = "entryBy")
    @Mapping(target = "createdAt",      source = "createdAt")
    UserDesignationResponse toResponse(UserDesignationEntity entity);
}