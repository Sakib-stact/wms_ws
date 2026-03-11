package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.noncompliance;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class NonComplianceUpdateRequest {

    @Size(max = 15, message = "NC code must not exceed 15 characters")
    private String ncCode;

    @Size(max = 100, message = "NC From must not exceed 100 characters")
    private String ncFrom;

    @NotNull
    private Long reqId;

    private Long manufactureId;
    private Long materialId;
    private Integer uomId;

    private Integer totalContainer;
    private Double weightPerContainer;
    private Double totalWeight;

    private LocalDate qcDate;

    @Size(max = 20, message = "NC type must not exceed 20 characters")
    private String ncType;

    @Size(max = 500, message = "Description must not exceed 500 characters")
    private String description;

    private Long inspectById;
    private Integer status;
}
