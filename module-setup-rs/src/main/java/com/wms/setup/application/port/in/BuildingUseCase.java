package com.wms.setup.application.port.in;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.building.BuildingCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.building.BuildingResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.building.BuildingUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BuildingUseCase {
    BuildingResponse create(BuildingCreateRequest buildingCreateRequest);
    BuildingResponse update(Long id, BuildingUpdateRequest buildingUpdateRequest);
    Page<BuildingResponse> getAll(Pageable pageable);
    BuildingResponse getById(Long id);
    void softDelete(Long id);
}