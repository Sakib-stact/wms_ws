package com.wms.setup.application.port.in;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.uom.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UomUseCase {

    UomResponse create(UomCreateRequest request);

    UomResponse update(Integer uomId, UomUpdateRequest request);

    UomResponse getById(Integer uomId);

    Page<UomResponse> getAll(Pageable pageable, String searchTerm);

    void softDelete(Integer uomId);
}