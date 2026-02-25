package com.wms.user.infrastructure.adapter.inbound.rest.dto.department;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class DepartmentCreateRequest {

    @NotBlank
    @Size(max = 10)
    private String deptCode;

    @NotBlank
    @Size(max = 100)
    private String deptName;

//    @NotNull
//    private Integer companyId;

    private Integer appId;
}


