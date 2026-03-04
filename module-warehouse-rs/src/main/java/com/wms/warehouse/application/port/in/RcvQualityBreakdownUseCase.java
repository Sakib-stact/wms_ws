package com.wms.warehouse.application.port.in;

import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvqualitybreakdown.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RcvQualityBreakdownUseCase {

    RcvQualityBreakdownResponse create(RcvQualityBreakdownCreateRequest request);

    RcvQualityBreakdownResponse update(Long breakdownId, RcvQualityBreakdownUpdateRequest request);

    RcvQualityBreakdownResponse getById(Long breakdownId);

    Page<RcvQualityBreakdownResponse> getAll(Pageable pageable, String searchTerm);

    void softDelete(Long breakdownId);
}