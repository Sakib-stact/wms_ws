package com.wms.setup.infrastructure.adapter.outbound.persistence.doctype.repo;

import com.wms.setup.infrastructure.adapter.outbound.persistence.doctype.entity.DocTypeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
public interface DocTypeJpaRepo extends JpaRepository<DocTypeEntity, Integer> {

    boolean existsByDocTypeCode(String docTypeCode);

    @Query("""
        SELECT d FROM DocTypeEntity d
        WHERE LOWER(d.docTypeCode) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
           OR LOWER(d.docTypeLabel) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
    """)
    Page<DocTypeEntity> search(@Param("searchTerm") String searchTerm, Pageable pageable);
}