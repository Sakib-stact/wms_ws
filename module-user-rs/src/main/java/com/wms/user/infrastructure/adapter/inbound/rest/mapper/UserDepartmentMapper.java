package com.wms.user.infrastructure.adapter.inbound.rest.mapper;

import com.wms.user.infrastructure.adapter.inbound.rest.dto.userdepartment.UserDepartmentResponse;
import com.wms.user.infrastructure.adapter.outbound.persistence.department.entity.UserDepartmentEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserDepartmentMapper {

    @Mapping(target = "userDeptId",  source = "userDeptId")
    @Mapping(target = "userId",      source = "user.userId")
    @Mapping(target = "userName",    source = "user.userName")
    @Mapping(target = "deptId",      source = "department.deptId")
    @Mapping(target = "deptName",    source = "department.deptName")
    @Mapping(target = "isActive",    source = "isActive")
    @Mapping(target = "entryBy",     source = "entryBy")
    @Mapping(target = "createdAt",   source = "createdAt")
    UserDepartmentResponse toResponse(UserDepartmentEntity entity);
}