package com.wms.warehouse.application.port.in;

import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.document.DocumentCreateRequest;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.document.DocumentResponse;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.document.DocumentUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface DocumentUseCase {

    DocumentResponse create(DocumentCreateRequest request);

    DocumentResponse update(Integer docId, DocumentUpdateRequest request);

    DocumentResponse getById(Integer docId);

    Page<DocumentResponse> getAll(Pageable pageable, String searchTerm);

    void softDelete(Integer docId);
}
