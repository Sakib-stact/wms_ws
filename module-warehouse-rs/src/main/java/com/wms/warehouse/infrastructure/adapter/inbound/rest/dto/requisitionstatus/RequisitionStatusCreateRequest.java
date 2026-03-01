package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.requisitionstatus;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RequisitionStatusCreateRequest {

    @NotNull(message = "Requisition ID is required")
    @Positive(message = "Requisition ID must be positive")
    private Integer reqId;

    @Positive(message = "Status value must be positive")
    private Integer status;
}
