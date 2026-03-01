package com.wms.warehouse.application.port.in;

import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.requisitionstatus.RequisitionStatusCreateRequest;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.requisitionstatus.RequisitionStatusResponse;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.requisitionstatus.RequisitionStatusUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RequisitionStatusUseCase {

    RequisitionStatusResponse create(RequisitionStatusCreateRequest request);

    RequisitionStatusResponse update(Long reqStatusId, RequisitionStatusUpdateRequest request);

    RequisitionStatusResponse getById(Long reqStatusId);

    Page<RequisitionStatusResponse> getAll(Pageable pageable, String searchTerm);

    void softDelete(Long reqStatusId);
}
