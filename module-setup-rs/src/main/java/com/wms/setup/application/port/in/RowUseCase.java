package com.wms.setup.application.port.in;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.row.RowCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.row.RowResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.row.RowUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RowUseCase {

    RowResponse create(RowCreateRequest request);

    RowResponse update(Long rowId, RowUpdateRequest request);

    RowResponse getById(Long rowId);

    Page<RowResponse> getAll(Pageable pageable);

    Page<RowResponse> getAllByZoneId(Long zoneId, Pageable pageable);

    void softDelete(Long rowId);
}
