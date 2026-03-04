package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvqualityverification;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RcvQualityVerificationCreateRequest {

    @NotNull(message = "Process ID is required")
    private Long processId;

    private Long inspectedById;
    private Long reviewedById;
    private Long approvedById;

    @Size(max = 15, message = "Reference Sop No must not exceed 15 characters")
    private String refSopNo;

    @Size(max = 500, message = "Remarks must not exceed 500 characters")
    private String remarks;
}