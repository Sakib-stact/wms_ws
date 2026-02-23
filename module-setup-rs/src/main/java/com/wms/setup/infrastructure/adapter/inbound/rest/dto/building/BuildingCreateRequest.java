package com.wms.setup.infrastructure.adapter.inbound.rest.dto.building;

import com.wms.setup.infrastructure.adapter.outbound.persistence.building.entity.BuildingEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BuildingCreateRequest {

    @NotBlank(message = "Building code is required")
    @Size(max = 10, message = "Building code must not exceed 10 characters")
    private String buildingCode;

    @NotBlank(message = "Building name is required")
    @Size(max = 150, message = "Building name must not exceed 150 characters")
    private String buildingName;

    private BuildingEntity.EnumIsActive isActive;
}
