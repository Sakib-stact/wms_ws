package com.wms.setup.application.port.out;

import com.wms.setup.infrastructure.adapter.outbound.persistence.row.entity.RowEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface RowRepoPort {

    RowEntity save(RowEntity row);

    List<RowEntity> saveAll(List<RowEntity> rows);

    Optional<RowEntity> findById(Long rowId);

    Page<RowEntity> findAll(Pageable pageable);

    RowEntity findByZone_ZoneIdAndRowName(Long zoneId, String rowName);

    Page<RowEntity> findAllByZone_ZoneId(Long zoneId, Pageable pageable);

    boolean existsByRowCode(String rowCode);

    void deleteById(Long rowId);
}
