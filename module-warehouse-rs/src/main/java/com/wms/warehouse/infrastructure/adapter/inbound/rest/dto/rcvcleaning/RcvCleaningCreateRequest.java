package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvcleaning;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class RcvCleaningCreateRequest {

    @NotNull(message = "Process ID is required")
    private Long processId;

    private LocalDate cleaningDate;

    private Integer isPassed;

    @Size(max = 500, message = "Note must not exceed 500 characters")
    private String note;
}