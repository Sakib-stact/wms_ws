package com.wms.setup.application.port.in;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.rawmaterial.RawMaterialCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.rawmaterial.RawMaterialResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.rawmaterial.RawMaterialUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RawMaterialUseCase {

    RawMaterialResponse create(RawMaterialCreateRequest request);

    RawMaterialResponse update(Long materialId, RawMaterialUpdateRequest request);

    RawMaterialResponse getById(Long materialId,String timezone);

    Page<RawMaterialResponse> getAll(Pageable pageable, String searchTerm,String timezone);

    void softDelete(Long materialId);
}
