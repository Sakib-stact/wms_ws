package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvdocverification;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RcvDocVerificationUpdateRequest {

    private Long processId;

    private Long docId;

    private Integer docTypeId;

    private Integer isView;

    private Integer isPassed;
}
