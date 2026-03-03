package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvprocess;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RcvProcessCreateRequest {

    @NotNull(message = "ReqId is required")
    private Long reqId;

    private Long ncId;
    private Long notificationId;

    private Integer stepNo;

    private Integer isPassed;
    private Integer isSendToNcz;
}
