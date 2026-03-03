package com.wms.warehouse.infrastructure.adapter.outbound.persistence.noncompliance.repo;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.noncompliance.entity.NonComplianceEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;

@Repository
public interface NonComplianceJpaRepo extends JpaRepository<NonComplianceEntity, Long> {

    boolean existsByNcCode(String ncCode);

    @Query("""
        SELECT n FROM NonComplianceEntity n
        WHERE LOWER(n.ncCode) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
           OR LOWER(n.ncFrom) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
           OR LOWER(n.ncType) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
    """)
    Page<NonComplianceEntity> search(@Param("searchTerm") String searchTerm, Pageable pageable);
}