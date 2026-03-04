package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvcleaning;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class RcvCleaningResponse {

    private Long cleanId;
    private Long processId;
    private LocalDate cleaningDate;
    private Integer isPassed;
    private String note;
}