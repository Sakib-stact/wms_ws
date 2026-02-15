package com.wms.user.infrastructure.adapter.inbound.rest.mapper;

import com.wms.user.infrastructure.adapter.inbound.rest.dto.department.DepartmentResponse;
import com.wms.user.infrastructure.adapter.outbound.persistence.department.entity.DepartmentEntity;

public final class DepartmentMapper {
    private DepartmentMapper() {}

    public static DepartmentResponse toResponse(DepartmentEntity e) {
        DepartmentResponse r = new DepartmentResponse();
        r.setDeptId(e.getDeptId());
        r.setDeptCode(e.getDeptCode());
        r.setDeptName(e.getDeptName());
        r.setIsActive(e.getIsActive());
        r.setAppId(e.getAppId());
        r.setCompanyId(e.getCompanyId());
        r.setDepartmentId(e.getDeptId());
        r.setEntryBy(e.getEntryBy());
        r.setCreatedAt(e.getCreatedAt());
        r.setLastUpdateBy(e.getLastUpdateBy());
        r.setLastUpdatedAt(e.getLastUpdatedAt());
        return r;
    }
}


