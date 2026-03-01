package com.wms.warehouse.infrastructure.adapter.outbound.persistence.requisitionstatus.repo;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.requisitionstatus.entity.RequisitionStatusEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface RequisitionStatusJpaRepo extends JpaRepository<RequisitionStatusEntity, Long> {

    @Query("""
    SELECT r FROM RequisitionStatusEntity r
    WHERE r.isActive = 1
      AND (
            LOWER(CAST(r.reqId AS string)) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
          )
""")
    Page<RequisitionStatusEntity> search(@Param("searchTerm") String searchTerm, Pageable pageable);
}