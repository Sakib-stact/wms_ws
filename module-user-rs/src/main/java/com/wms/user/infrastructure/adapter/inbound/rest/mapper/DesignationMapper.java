package com.wms.user.infrastructure.adapter.inbound.rest.mapper;

import com.wms.user.infrastructure.adapter.inbound.rest.dto.designation.DesignationCreateRequest;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.designation.DesignationResponse;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.designation.DesignationUpdateRequest;
import com.wms.user.infrastructure.adapter.outbound.persistence.designation.entity.DesignationEntity;

public class DesignationMapper {

    public static DesignationEntity toEntity(DesignationCreateRequest request) {
        DesignationEntity entity = new DesignationEntity();
        entity.setDesigCode(request.getDesigCode());
        entity.setDesigName(request.getDesigName());
        entity.setAppId(request.getAppId());
        return entity;
    }

    public static void updateEntity(DesignationEntity entity, DesignationUpdateRequest request) {
        if (request.getDesigCode() != null) {
            entity.setDesigCode(request.getDesigCode());
        }
        if (request.getDesigName() != null) {
            entity.setDesigName(request.getDesigName());
        }
        if (request.getAppId() != null) {
            entity.setAppId(request.getAppId());
        }
    }

    public static DesignationResponse toResponse(DesignationEntity entity) {
        return DesignationResponse.builder()
                .designationId(entity.getDesignationId())
                .desigCode(entity.getDesigCode())
                .desigName(entity.getDesigName())
                .isActive(entity.getIsActive())
                .appId(entity.getAppId())
//                .departmentId(entity.getDepartmentId())
                .entryBy(entity.getEntryBy())
                .createdAt(entity.getCreatedAt())
                .lastUpdateBy(entity.getLastUpdateBy())
                .lastUpdatedAt(entity.getLastUpdatedAt())
                .build();
    }
}