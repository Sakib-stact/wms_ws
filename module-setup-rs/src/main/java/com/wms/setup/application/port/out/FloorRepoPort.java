package com.wms.setup.application.port.out;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor.FloorCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor.FloorResponse;

import java.util.List;

public interface FloorRepoPort {
    boolean existingFloorCode(String floreCode);
    void save(FloorCreateRequest floorCreateRequest);
    List<FloorResponse> getAll();
    FloorResponse findById();
}
