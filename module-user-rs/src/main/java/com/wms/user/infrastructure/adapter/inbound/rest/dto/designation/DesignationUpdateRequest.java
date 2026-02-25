package com.wms.user.infrastructure.adapter.inbound.rest.dto.designation;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class DesignationUpdateRequest {

    @Size(max = 10, message = "Designation code must not exceed 10 characters")
    private String desigCode;

    @Size(max = 50, message = "Designation name must not exceed 50 characters")
    private String desigName;

    private Integer appId;
}