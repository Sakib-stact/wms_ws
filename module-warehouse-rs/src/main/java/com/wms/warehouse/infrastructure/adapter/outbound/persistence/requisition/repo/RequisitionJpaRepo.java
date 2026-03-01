package com.wms.warehouse.infrastructure.adapter.outbound.persistence.requisition.repo;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.requisition.entity.RequisitionEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface RequisitionJpaRepo extends JpaRepository<RequisitionEntity, Integer> {

    boolean existsByReqNoAndIsActive(String reqNo, Integer isActive);

    @Query("""
        SELECT r FROM RequisitionEntity r
        WHERE r.isActive = 1
    """)
    Page<RequisitionEntity> findAllActive(Pageable pageable);

    @Query("""
        SELECT r FROM RequisitionEntity r
        WHERE r.isActive = 1
          AND LOWER(r.reqNo) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
    """)
    Page<RequisitionEntity> search(@Param("searchTerm") String searchTerm, Pageable pageable);
}
