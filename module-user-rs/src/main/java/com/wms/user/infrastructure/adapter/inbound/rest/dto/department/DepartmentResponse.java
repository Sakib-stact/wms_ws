package com.wms.user.infrastructure.adapter.inbound.rest.dto.department;

import lombok.Data;

import java.time.Instant;
import java.time.OffsetDateTime;

@Data
public class DepartmentResponse {
    private Integer deptId;
    private String deptCode;
    private String deptName;

    private Integer isActive;
    private Integer appId;
    private Integer companyId;
    private Integer departmentId;
    private Long entryBy;
    private Instant createdAt;
    private Long lastUpdateBy;
    private Instant lastUpdatedAt;
}


