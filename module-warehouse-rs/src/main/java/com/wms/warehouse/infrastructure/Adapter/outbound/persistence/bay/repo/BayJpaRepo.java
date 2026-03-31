package com.wms.warehouse.infrastructure.adapter.outbound.persistence.bay.repo;

import com.wms.warehouse.domain.model.Bay;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bay.entitys.BayEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Range;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BayJpaRepo extends JpaRepository<BayEntity,Long> {

    @Query(value = "SELECT l.row_code FROM setup_row l WHERE l.row_id = :rowId", nativeQuery = true)
    String findRowCode(@Param("rowId") Long rowId);

    List<BayEntity> findByRowIdOrderByIdAsc(Long rowId);

    Page<BayEntity> findAllByRowId(Long rowId, Pageable pageable);
}
