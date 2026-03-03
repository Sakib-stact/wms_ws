package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.noncompliance;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class NonComplianceResponse {

    private Long ncId;
    private String ncCode;
    private String ncFrom;

    private Long reqId;
    private Long manufactureId;
    private Long materialId;
    private Integer uomId;

    private Integer totalContainer;
    private Double weightPerContainer;
    private Double totalWeight;

    private LocalDate qcDate;
    private String ncType;
    private String description;

    private Long inspectById;

    private Integer status;
}