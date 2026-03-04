package com.wms.setup.application.service;

import com.wms.setup.application.port.in.DocTypeUseCase;
import com.wms.setup.application.port.out.DocTypeRepoPort;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.doctype.DocTypeCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.doctype.DocTypeResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.doctype.DocTypeUpdateRequest;
import com.wms.setup.infrastructure.adapter.outbound.persistence.doctype.entity.DocTypeEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
@Slf4j
public class DocTypeService implements DocTypeUseCase {

    private final DocTypeRepoPort repoPort;

    @Override
    @Transactional
    public DocTypeResponse create(DocTypeCreateRequest request) {

        log.info("Creating DocType with code: {}", request.getDocTypeCode());

        if (repoPort.existsByDocTypeCode(request.getDocTypeCode())) {
            throw new IllegalArgumentException("Document type code already exists");
        }

        DocTypeEntity entity = new DocTypeEntity();
        entity.setDocTypeCode(request.getDocTypeCode().toUpperCase());
        entity.setDocTypeLabel(request.getDocTypeLabel());

        DocTypeEntity saved = repoPort.save(entity);

        log.info("DocType created successfully with ID: {}", saved.getDocTypeId());

        return toResponse(saved);
    }

    @Override
    @Transactional
    public DocTypeResponse update(Integer docTypeId, DocTypeUpdateRequest request) {

        log.info("Updating DocType with ID: {}", docTypeId);

        DocTypeEntity existing = repoPort.findById(docTypeId)
                .orElseThrow(() -> new IllegalArgumentException("Document type not found"));

        if (request.getDocTypeCode() != null && !request.getDocTypeCode().isBlank()) {
            existing.setDocTypeCode(request.getDocTypeCode());
        }

        if (request.getDocTypeLabel() != null && !request.getDocTypeLabel().isBlank()) {
            existing.setDocTypeLabel(request.getDocTypeLabel());
        }

        log.info("DocType updated successfully with ID: {}", docTypeId);

        return toResponse(repoPort.save(existing));
    }

    @Override
    @Transactional(readOnly = true)
    public DocTypeResponse getById(Integer docTypeId) {

        log.info("Fetching DocType with ID: {}", docTypeId);

        DocTypeEntity entity = repoPort.findById(docTypeId)
                .orElseThrow(() -> new IllegalArgumentException("Document type not found"));

        return toResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<DocTypeResponse> getAll(Pageable pageable, String searchTerm) {

        log.info("Fetching all DocType with page: {}, size: {}",
                pageable.getPageNumber(),
                pageable.getPageSize());

        Page<DocTypeEntity> page =
                (searchTerm == null || searchTerm.isBlank())
                        ? repoPort.findAll(pageable)
                        : repoPort.search(searchTerm, pageable);

        return page.map(this::toResponse);
    }

    @Override
    @Transactional
    public void softDelete(Integer docTypeId) {

        log.info("Deleting DocType with ID: {}", docTypeId);

        if (repoPort.findById(docTypeId).isEmpty()) {
            throw new IllegalArgumentException("Document type not found");
        }

        log.info("DocType deleted successfully with ID: {}", docTypeId);

        repoPort.deleteById(docTypeId);
    }

    private DocTypeResponse toResponse(DocTypeEntity entity) {

        DocTypeResponse response = new DocTypeResponse();
        response.setDocTypeId(entity.getDocTypeId());
        response.setDocTypeCode(entity.getDocTypeCode());
        response.setDocTypeLabel(entity.getDocTypeLabel());
        return response;
    }
}