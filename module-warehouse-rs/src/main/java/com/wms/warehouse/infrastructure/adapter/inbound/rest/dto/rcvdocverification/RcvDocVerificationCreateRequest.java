package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvdocverification;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RcvDocVerificationCreateRequest {

    @NotNull(message = "Process ID is required")
    private Long processId;

    @NotNull(message = "Document ID is required")
    private Integer docId;

    private Integer docTypeId;

    private Integer isView;

    private Integer isPassed;
}