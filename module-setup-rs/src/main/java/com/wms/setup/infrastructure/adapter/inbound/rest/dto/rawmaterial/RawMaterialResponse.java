package com.wms.setup.infrastructure.adapter.inbound.rest.dto.rawmaterial;

import lombok.Getter;
import lombok.Setter;
import java.time.Instant;

@Getter
@Setter
public class RawMaterialResponse {

    private Long materialId;
    private String materialCode;
    private String materialName;
    private String materialType;
    private Double minSampleQty;
    private Integer uomId;
    private String uomCode;
    private Double reTestPeriod;
    private String periodIdentifier;
    private Double lowStockAlertQty;
    private String packSize;

    // audit fields from AuditableJpaEntity
    private Integer isActive;
    private Long entryBy;
    private Instant createdAt;
}
