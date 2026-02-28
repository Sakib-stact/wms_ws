package com.wms.setup.infrastructure.adapter.inbound.rest.dto.uom;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UomUpdateRequest {

    @Size(max = 10, message = "UOM code must not exceed 10 characters")
    private String uomCode;

    @Size(max = 50, message = "UOM name must not exceed 50 characters")
    private String uomName;

    @Size(max = 10, message = "UOM short code must not exceed 10 characters")
    private String uomShortCode;
}