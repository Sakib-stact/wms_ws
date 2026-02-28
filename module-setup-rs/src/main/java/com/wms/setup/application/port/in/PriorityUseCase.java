package com.wms.setup.application.port.in;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.priority.PriorityCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.priority.PriorityResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.priority.PriorityUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PriorityUseCase {

    PriorityResponse create(PriorityCreateRequest request);

    PriorityResponse update(Integer priorityId, PriorityUpdateRequest request);

    PriorityResponse getById(Integer priorityId);

    Page<PriorityResponse> getAll(Pageable pageable, String searchTerm);

    void softDelete(Integer priorityId);
}