package com.wms.user.infrastructure.adapter.inbound.rest.mapper;

import com.wms.user.infrastructure.adapter.inbound.rest.dto.user.UserRegistrationRequest;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.user.UserResponse;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.user.UserUpdateRequest;
import com.wms.user.infrastructure.adapter.outbound.persistence.user.entity.UserEntity;

public class UserMapper {

    public static UserEntity toEntity(UserRegistrationRequest request) {
        UserEntity entity = new UserEntity();
        entity.setUserCode(request.getUserCode());
        entity.setUserName(request.getUserName());
        entity.setUserFullName(request.getUserFullName());
        entity.setPassword(request.getPassword());
        entity.setEmail(request.getEmail());
        entity.setMobileNo1(request.getMobileNo1());
        entity.setMobileNo2(request.getMobileNo2());
        entity.setCurrentAddress(request.getCurrentAddress());
        entity.setPermanentAddress(request.getPermanentAddress());
        entity.setNationality(request.getNationality());
        entity.setGender(request.getGender());
        entity.setAvatarUrl(request.getAvatarUrl());
        return entity;
    }

    public static void updateEntity(UserEntity entity, UserUpdateRequest request) {
        if (request.getUserName() != null) {
            entity.setUserName(request.getUserName());
        }
        if (request.getUserFullName() != null) {
            entity.setUserFullName(request.getUserFullName());
        }
        if (request.getPassword() != null) {
            entity.setPassword(request.getPassword());
        }
        if (request.getEmail() != null) {
            entity.setEmail(request.getEmail());
        }
        if (request.getMobileNo1() != null) {
            entity.setMobileNo1(request.getMobileNo1());
        }
        if (request.getMobileNo2() != null) {
            entity.setMobileNo2(request.getMobileNo2());
        }
        if (request.getCurrentAddress() != null) {
            entity.setCurrentAddress(request.getCurrentAddress());
        }
        if (request.getPermanentAddress() != null) {
            entity.setPermanentAddress(request.getPermanentAddress());
        }
        if (request.getNationality() != null) {
            entity.setNationality(request.getNationality());
        }
        if (request.getGender() != null) {
            entity.setGender(request.getGender());
        }
        if (request.getAvatarUrl() != null) {
            entity.setAvatarUrl(request.getAvatarUrl());
        }
        if (request.getStatus() != null) {
            entity.setStatus(request.getStatus());
        }
    }

    public static UserResponse toResponse(UserEntity entity) {
        return UserResponse.builder()
                .userId(entity.getUserId())
                .userCode(entity.getUserCode())
                .userName(entity.getUserName())
                .userFullName(entity.getUserFullName())
                .email(entity.getEmail())
                .mobileNo1(entity.getMobileNo1())
                .mobileNo2(entity.getMobileNo2())
                .currentAddress(entity.getCurrentAddress())
                .permanentAddress(entity.getPermanentAddress())
                .nationality(entity.getNationality())
                .gender(entity.getGender())
                .avatarUrl(entity.getAvatarUrl())
                .status(entity.getStatus())
                .companyId(entity.getCompanyId() != null ? entity.getCompanyId().longValue() : null)
                .departmentId(entity.getDepartmentId() != null ? entity.getDepartmentId().longValue() : null)
                .isActive(entity.getIsActive())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getLastUpdatedAt())
                .createdBy(entity.getEntryBy())
                .updatedBy(entity.getLastUpdateBy())
                .build();
    }
}