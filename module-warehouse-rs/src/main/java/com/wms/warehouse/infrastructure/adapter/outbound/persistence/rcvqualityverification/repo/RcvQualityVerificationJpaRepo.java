package com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvqualityverification.repo;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvqualityverification.entity.RcvQualityVerificationEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface RcvQualityVerificationJpaRepo
        extends JpaRepository<RcvQualityVerificationEntity, Long> {

    @Query("""
        SELECT q FROM RcvQualityVerificationEntity q
        WHERE LOWER(q.refSopNo) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
           OR LOWER(q.remarks) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
    """)
    Page<RcvQualityVerificationEntity> search(
            @Param("searchTerm") String searchTerm,
            Pageable pageable);
}