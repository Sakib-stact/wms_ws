package com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvqualitybreakdown.repo;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvqualitybreakdown.entity.RcvQualityBreakdownEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface RcvQualityBreakdownJpaRepo
        extends JpaRepository<RcvQualityBreakdownEntity, Long> {

    @Query("""
        SELECT b FROM RcvQualityBreakdownEntity b
        WHERE LOWER(b.remarks) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
    """)
    Page<RcvQualityBreakdownEntity> search(
            @Param("searchTerm") String searchTerm,
            Pageable pageable);
}