package com.wms.warehouse.application.port.in;

import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.noncompliance.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface NonComplianceUseCase {

    NonComplianceResponse create(NonComplianceCreateRequest request);

    NonComplianceResponse update(Long ncId, NonComplianceUpdateRequest request);

    NonComplianceResponse getById(Long ncId);

    Page<NonComplianceResponse> getAll(Pageable pageable, String searchTerm);

    void softDelete(Long ncId);
}
