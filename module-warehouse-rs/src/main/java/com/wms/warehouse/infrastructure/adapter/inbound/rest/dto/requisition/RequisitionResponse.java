package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.requisition;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class RequisitionResponse {

    private Integer reqId;
    private String reqNo;
    private Long materialId;
    private Double reqQty;
    private Integer uomId;
    private Integer priorityId;
    private Instant prefRcvDate;
    private Integer prefManufactureId;
    private Integer prefCountryId;
    private String additionalNote;
    private Integer lastStatus;
}
