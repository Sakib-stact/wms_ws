package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.bay;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BayResponse {
    private Long bayId;
    private String bayCode;
    private String bayName;
    private Double bayHeightInMeter;
    private Double bayWidthInMeter;
    private long rowId;
}
