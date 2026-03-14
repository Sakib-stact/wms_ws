package com.wms.setup.application.port.in;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor.FloorCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor.FloorResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor.FloorUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface FloorUseCase {
    List<FloorResponse> create(FloorCreateRequest request);
    FloorResponse update(Long floorId, FloorUpdateRequest request);
    FloorResponse getById(Long floorId);
    Page<FloorResponse> getAll(Pageable pageable);
    Page<FloorResponse> getAllByBuilding(Long buildingId, Pageable pageable);
    void softDelete(Long floorId);
}