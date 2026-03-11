package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvqualitybreakdown;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RcvQualityBreakdownResponse {

    private Long breakdownId;
    private Long qualityVId;
    private Integer paramId;
    private Integer isChecked;
    private Integer isPassed;
    private Integer isDent;
    private Integer dentQty;
    private String remarks;
}