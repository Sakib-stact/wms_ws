package com.wms.setup.application.port.out;

import com.wms.setup.infrastructure.adapter.outbound.persistence.doctype.entity.DocTypeEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface DocTypeRepoPort {

    DocTypeEntity save(DocTypeEntity entity);

    Optional<DocTypeEntity> findById(Integer docTypeId);

    Page<DocTypeEntity> findAll(Pageable pageable);

    Page<DocTypeEntity> search(String searchTerm, Pageable pageable);

    void deleteById(Integer docTypeId);

    boolean existsByDocTypeCode(String docTypeCode);
}