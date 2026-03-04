package com.wms.setup.application.port.in;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.doctype.DocTypeCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.doctype.DocTypeResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.doctype.DocTypeUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface DocTypeUseCase {

    DocTypeResponse create(DocTypeCreateRequest request);

    DocTypeResponse update(Integer docTypeId, DocTypeUpdateRequest request);

    DocTypeResponse getById(Integer docTypeId);

    Page<DocTypeResponse> getAll(Pageable pageable, String searchTerm);

    void softDelete(Integer docTypeId);
}