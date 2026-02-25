package com.wms.setup.infrastructure.adapter.outbound.persistence.doctype.adapter;

import com.wms.setup.application.port.out.DocTypeRepoPort;
import com.wms.setup.infrastructure.adapter.outbound.persistence.doctype.entity.DocTypeEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.doctype.repo.DocTypeJpaRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import org.springframework.data.domain.Page;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class DocTypePersistenceAdapter implements DocTypeRepoPort {

    private final DocTypeJpaRepo jpaRepo;

    @Override
    public DocTypeEntity save(DocTypeEntity entity) {
        return jpaRepo.save(entity);
    }

    @Override
    public Optional<DocTypeEntity> findById(Integer docTypeId) {
        return jpaRepo.findById(docTypeId);
    }

    @Override
    public Page<DocTypeEntity> findAll(Pageable pageable) {
        return jpaRepo.findAll(pageable);
    }

    @Override
    public Page<DocTypeEntity> search(String searchTerm, Pageable pageable) {
        return jpaRepo.search(searchTerm, pageable);
    }

    @Override
    public void deleteById(Integer docTypeId) {
        jpaRepo.deleteById(docTypeId);
    }

    @Override
    public boolean existsByDocTypeCode(String docTypeCode) {
        return jpaRepo.existsByDocTypeCode(docTypeCode);
    }
}