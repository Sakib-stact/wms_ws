package com.wms.user.infrastructure.adapter.inbound.rest.dto.userdepartment;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserDepartmentAssignRequest {
    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Department ID is required")
    private Integer deptId;
}