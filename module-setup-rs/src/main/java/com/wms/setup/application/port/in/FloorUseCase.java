package com.wms.setup.application.port.in;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor.FloorCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor.FloorResponse;

import java.util.List;

public interface FloorUseCase {
    void createFloor(FloorCreateRequest createRequest);
    List<FloorResponse> getAllFloor();
    FloorResponse getById(long id);
}
