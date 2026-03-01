package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.requisition;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class RequisitionCreateRequest {

    @NotBlank(message = "Requisition number is required")
    @Size(max = 20, message = "Requisition number must not exceed 20 characters")
    private String reqNo;

    private Long materialId;

    @Positive(message = "Requested quantity must be greater than zero")
    private Double reqQty;

    private Integer uomId;

    private Integer priorityId;

    private Instant prefRcvDate;

    private Integer prefManufactureId;

    private Integer prefCountryId;

    @Size(max = 1000, message = "Additional note must not exceed 1000 characters")
    private String additionalNote;
}

