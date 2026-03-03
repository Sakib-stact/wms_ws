package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvprocess;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RcvProcessResponse {

    private Long processId;
    private Long reqId;
    private Long ncId;
    private Long notificationId;
    private Integer stepNo;
    private Integer isPassed;
    private Integer isSendToNcz;
}
