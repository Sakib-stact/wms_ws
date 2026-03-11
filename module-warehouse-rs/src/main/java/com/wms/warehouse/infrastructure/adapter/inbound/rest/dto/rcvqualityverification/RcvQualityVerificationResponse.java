package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvqualityverification;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RcvQualityVerificationResponse {

    private Long qualityVId;
    private Long processId;

    private Long inspectedById;
    private Long reviewedById;
    private Long approvedById;

    private String refSopNo;
    private String remarks;
}