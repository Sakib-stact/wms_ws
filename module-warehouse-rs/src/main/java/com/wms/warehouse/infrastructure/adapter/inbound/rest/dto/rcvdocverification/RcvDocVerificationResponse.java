package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvdocverification;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RcvDocVerificationResponse {

    private Long docVerificationId;
    private Long processId;
    private Integer docId;
    private Integer docTypeId;
    private Integer isView;
    private Integer isPassed;
}