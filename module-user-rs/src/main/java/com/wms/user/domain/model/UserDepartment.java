package com.wms.user.domain.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class UserDepartment extends BaseEntity {

    private Long userDeptId;
    private Long userId;
    private Long deptId;
}


