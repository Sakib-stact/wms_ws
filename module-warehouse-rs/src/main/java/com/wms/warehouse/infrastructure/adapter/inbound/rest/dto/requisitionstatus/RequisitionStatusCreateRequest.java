package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.requisitionstatus;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RequisitionStatusCreateRequest {

    @Positive(message = "Requisition ID must be positive")
    private Long reqId;

    @Positive(message = "Status value must be positive")
    private Integer status;
}
