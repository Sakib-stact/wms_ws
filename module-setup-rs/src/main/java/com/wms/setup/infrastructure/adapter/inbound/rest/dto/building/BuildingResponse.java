package com.wms.setup.infrastructure.adapter.inbound.rest.dto.building;

public record BuildingResponse(
        Long buildingId,
        String buildingCode,
        String buildingName,
        Integer numberOfFloors,
        Integer isActive
) {}
