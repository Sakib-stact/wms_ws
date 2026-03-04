package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvqualitybreakdown;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RcvQualityBreakdownCreateRequest {

    @NotNull(message = "Quality Verification ID is required")
    private Long qualityVId;

    private Integer paramId;

    private Integer isChecked;
    private Integer isPassed;
    private Integer isDent;
    private Integer dentQty;

    @Size(max = 500, message = "Remarks must not exceed 500 characters")
    private String remarks;
}