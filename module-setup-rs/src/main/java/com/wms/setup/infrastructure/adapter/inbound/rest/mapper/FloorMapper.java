package com.wms.setup.infrastructure.adapter.inbound.rest.mapper;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.app.AppCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor.FloorCreateRequest;
import com.wms.setup.infrastructure.adapter.outbound.persistence.app.entity.AppEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.building.entity.BuildingEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.floor.entity.FloorEntity;

public class FloorMapper {

    public static FloorEntity floor(FloorCreateRequest request, BuildingEntity building){
        FloorEntity entity = FloorEntity.builder()
                .floorCode(request.getFloorCode())
                .building(building)
                .floorName(request.getFloorName())
                .floorLengthInMeter(request.getFloorLengthInMeter())
                .floorWidthInMeter(request.getFloorWidthInMeter())
                .floorHeightInMeter(request.getFloorHeightInMeter())
                .usableAreaInSqm(request.getUsableAreaInSqm())
                .isActive(request.getIsActive())
                .build();
        return entity;
    }

}
