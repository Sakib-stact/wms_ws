package com.wms.warehouse.application.port.out;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.documents.entity.DocumentEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface DocumentRepoPort {

    DocumentEntity save(DocumentEntity entity);

    Optional<DocumentEntity> findById(Integer docId);

    Page<DocumentEntity> findAll(Pageable pageable);

    Page<DocumentEntity> search(String searchTerm, Pageable pageable);

    void deleteById(Integer docId);
}