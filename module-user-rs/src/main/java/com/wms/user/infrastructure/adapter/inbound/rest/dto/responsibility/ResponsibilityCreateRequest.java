package com.wms.user.infrastructure.adapter.inbound.rest.dto.responsibility;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ResponsibilityCreateRequest {

    @NotBlank(message = "Responsibility code is required")
    @Size(max = 10, message = "Code must be at most 10 characters")
    private String resCode;

    @NotNull(message = "Designation ID is required")
    private Long designationId;

    @NotBlank(message = "Responsibility title is required")
    @Size(max = 200, message = "Title must be at most 200 characters")
    private String resTitle;

    @Size(max = 400, message = "Description must be at most 400 characters")
    private String resDes;
}