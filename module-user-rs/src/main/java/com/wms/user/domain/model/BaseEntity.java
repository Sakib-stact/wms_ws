package com.wms.user.domain.model;

import lombok.Data;

import java.time.OffsetDateTime;

@Data
public abstract class BaseEntity {

    private Integer isActive;
    private Integer appId;
    private Long companyId;
    private Long departmentId;
    private Long entryBy;
    private OffsetDateTime createdAt;
    private Long lastUpdateBy;
    private OffsetDateTime lastUpdatedAt;
}


