package com.wms.warehouse.infrastructure.adapter.outbound.persistence.documents.repo;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.documents.entity.DocumentEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface DocumentJpaRepo extends JpaRepository<DocumentEntity, Integer> {

    @Query("""
    SELECT d FROM DocumentEntity d
    WHERE LOWER(CAST(d.docId AS string)) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
       OR LOWER(CAST(d.requisition.reqId AS string)) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
       OR LOWER(CAST(d.notification.notificationId AS string)) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
""")
    Page<DocumentEntity> search(@Param("searchTerm") String searchTerm, Pageable pageable);
}