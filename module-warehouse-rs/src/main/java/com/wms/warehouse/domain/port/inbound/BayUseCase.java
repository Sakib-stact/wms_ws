package com.wms.warehouse.domain.port.inbound;

import com.wms.warehouse.domain.model.Bay;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.bay.BayCreateRequest;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.bay.BayItem;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.bay.BayResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface BayUseCase {
    List<BayResponse> create(List<BayItem> bays);

    Bay update(Long rowId, Bay request);

    BayResponse getById(Long bayId);

    Page<BayResponse> getAllByRowId(Long rowId, Pageable pageable);

    Page<BayResponse> getAll(Pageable pageable);

    BayResponse deleteById(Long id);
}
