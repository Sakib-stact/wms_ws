package com.wms.setup.infrastructure.adapter.inbound.rest.dto.priority;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PriorityCreateRequest {

    @NotBlank(message = "Priority code is required")
    @Size(max = 2, message = "Priority code must not exceed 2 characters")
    private String priorityCode;

    @Size(max = 50, message = "Priority label must not exceed 50 characters")
    private String priorityLabel;

    @Size(max = 2, message = "Type code must not exceed 2 characters")
    private String typeCode;
}