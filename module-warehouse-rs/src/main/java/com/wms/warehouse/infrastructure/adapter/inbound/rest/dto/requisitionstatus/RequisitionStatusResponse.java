package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.requisitionstatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RequisitionStatusResponse {

    private Long reqStatusId;
    private Long reqId;
    private Integer status;
}
