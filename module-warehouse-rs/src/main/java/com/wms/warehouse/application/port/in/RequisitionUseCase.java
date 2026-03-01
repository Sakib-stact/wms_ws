package com.wms.warehouse.application.port.in;

import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.requisition.RequisitionCreateRequest;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.requisition.RequisitionResponse;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.requisition.RequisitionUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RequisitionUseCase {

    RequisitionResponse create(RequisitionCreateRequest request);

    RequisitionResponse update(Integer reqId, RequisitionUpdateRequest request);

    RequisitionResponse getById(Integer reqId);

    Page<RequisitionResponse> getAll(Pageable pageable, String searchTerm);

    void softDelete(Integer reqId);
}
