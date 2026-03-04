package com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvdocverification.repo;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvdocverification.entity.RcvDocVerificationEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface RcvDocVerificationJpaRepo
        extends JpaRepository<RcvDocVerificationEntity, Long> {

    @Query("""
        SELECT r FROM RcvDocVerificationEntity r
        WHERE LOWER(CAST(r.docVerificationId AS string)) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
           OR LOWER(CAST(r.process.processId AS string)) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
           OR LOWER(CAST(r.document.docId AS string)) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
    """)

    Page<RcvDocVerificationEntity> search(
            @Param("searchTerm") String searchTerm,
            Pageable pageable
    );

}