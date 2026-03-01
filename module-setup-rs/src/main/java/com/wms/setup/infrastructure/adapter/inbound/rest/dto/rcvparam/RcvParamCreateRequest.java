package com.wms.setup.infrastructure.adapter.inbound.rest.dto.rcvparam;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RcvParamCreateRequest {

    @NotBlank(message = "Parameter code is required")
    @Size(max = 10, message = "Parameter code must not exceed 10 characters")
    private String paramCode;

    @Size(max = 150, message = "Parameter label must not exceed 150 characters")
    private String paramLabel;
}
