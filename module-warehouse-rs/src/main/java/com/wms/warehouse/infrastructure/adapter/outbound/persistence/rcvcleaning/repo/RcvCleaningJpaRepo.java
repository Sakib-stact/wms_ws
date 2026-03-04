package com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvcleaning.repo;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvcleaning.entity.RcvCleaningEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface RcvCleaningJpaRepo extends JpaRepository<RcvCleaningEntity, Long> {

    @Query("""
        SELECT r FROM RcvCleaningEntity r
        WHERE LOWER(r.note) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
    """)
    Page<RcvCleaningEntity> search(@Param("searchTerm") String searchTerm, Pageable pageable);
}