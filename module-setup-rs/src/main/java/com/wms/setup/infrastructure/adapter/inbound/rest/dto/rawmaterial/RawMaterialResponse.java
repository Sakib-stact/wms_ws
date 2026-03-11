package com.wms.setup.infrastructure.adapter.inbound.rest.dto.rawmaterial;

import lombok.Getter;
import lombok.Setter;
import java.time.Instant;
import java.time.LocalDateTime;

@Getter
@Setter
public class RawMaterialResponse {

    private Long materialId;
    private String materialCode;
    private String materialName;
    private String materialType;
    private Double samplingQty;
    private String samplingUom;
    private String lowStockUom;
    private Double reTestPeriod;
    private String periodIdentifier;
    private Double lowStockQty;
    private String packSize;

    // audit fields from AuditableJpaEntity
    private Integer isActive;
    private Long entryBy;
    private LocalDateTime createdAt;
}
