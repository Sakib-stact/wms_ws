package com.wms.setup.infrastructure.adapter.outbound.persistence.row.repo;

import com.wms.setup.infrastructure.adapter.outbound.persistence.row.entity.RowEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.zone.entity.ZoneEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RowJpaRepository extends JpaRepository<RowEntity,Long> {

    boolean existsByRowCode(String rowCode);

    Page<RowEntity> findAllByZone_ZoneId(Long zoneId, Pageable pageable);

    RowEntity findByZone_ZoneIdAndRowName(Long zoneId, String rowName);

}
