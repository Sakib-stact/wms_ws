package com.wms.warehouse.application.port.in;

import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvcleaning.RcvCleaningCreateRequest;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvcleaning.RcvCleaningResponse;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvcleaning.RcvCleaningUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RcvCleaningUseCase {

    RcvCleaningResponse create(RcvCleaningCreateRequest request);

    RcvCleaningResponse update(Long cleanId, RcvCleaningUpdateRequest request);

    RcvCleaningResponse getById(Long cleanId);

    Page<RcvCleaningResponse> getAll(Pageable pageable, String searchTerm);

    void softDelete(Long cleanId);
}