package com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvprocess.repo;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvprocess.entity.RcvProcessEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface RcvProcessJpaRepo extends JpaRepository<RcvProcessEntity, Long> {

    @Query("""
        SELECT r FROM RcvProcessEntity r
        WHERE r.requisition.reqId = :reqId
    """)
    Page<RcvProcessEntity> search(@Param("reqId") Long reqId, Pageable pageable);
}