package com.wms.user.domain.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class Department extends BaseEntity {

    private Long deptId;
    private String deptCode;
    private String deptName;
}


