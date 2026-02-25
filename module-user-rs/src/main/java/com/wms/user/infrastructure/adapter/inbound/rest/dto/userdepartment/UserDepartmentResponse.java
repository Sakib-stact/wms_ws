package com.wms.user.infrastructure.adapter.inbound.rest.dto.userdepartment;

import lombok.Builder;
import lombok.Data;
import java.time.Instant;

@Data
@Builder
public class UserDepartmentResponse {
    private Long    userDeptId;
    private Long    userId;
    private String  userName;
    private Integer deptId;
    private String  deptName;
    private Integer isActive;
    private Long    entryBy;
    private Instant createdAt;
}