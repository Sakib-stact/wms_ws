package com.wms.warehouse.application.port.in;

import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvprocess.RcvProcessCreateRequest;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvprocess.RcvProcessResponse;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvprocess.RcvProcessUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RcvProcessUseCase {

    RcvProcessResponse create(RcvProcessCreateRequest request);

    RcvProcessResponse update(Long processId, RcvProcessUpdateRequest request);

    RcvProcessResponse getById(Long processId);

    Page<RcvProcessResponse> getAll(Pageable pageable, Long reqId);

    void softDelete(Long processId);
}
