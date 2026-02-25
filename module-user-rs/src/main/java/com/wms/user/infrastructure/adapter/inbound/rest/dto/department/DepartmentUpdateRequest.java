package com.wms.user.infrastructure.adapter.inbound.rest.dto.department;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class DepartmentUpdateRequest {

    @Size(max = 10)
    private String deptCode;

    @Size(max = 100)
    private String deptName;

    private Integer appId;
//    private Integer companyId;
    private Integer departmentId;
}


