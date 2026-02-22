package com.wms.setup.infrastructure.adapter.inbound.rest.dto.building;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BuildingResponse {
    private Long buildingId;
    private String buildingCode;
    private String buildingName;
    private String isActive;
}
