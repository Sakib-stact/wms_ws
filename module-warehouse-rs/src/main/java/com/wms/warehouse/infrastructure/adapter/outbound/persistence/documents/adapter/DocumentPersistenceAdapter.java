package com.wms.warehouse.infrastructure.adapter.outbound.persistence.documents.adapter;


import com.wms.warehouse.application.port.out.DocumentRepoPort;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.documents.entity.DocumentEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.documents.repo.DocumentJpaRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class DocumentPersistenceAdapter implements DocumentRepoPort {

    private final DocumentJpaRepo jpaRepo;

    @Override
    public DocumentEntity save(DocumentEntity entity) {
        return jpaRepo.save(entity);
    }

    @Override
    public Optional<DocumentEntity> findById(Integer docId) {
        return jpaRepo.findById(docId);
    }

    @Override
    public Page<DocumentEntity> findAll(Pageable pageable) {
        return jpaRepo.findAll(pageable);
    }

    @Override
    public Page<DocumentEntity> search(String searchTerm, Pageable pageable) {
        return jpaRepo.search(searchTerm, pageable);
    }

    @Override
    public void deleteById(Integer docId) {
        jpaRepo.deleteById(docId);
    }
}