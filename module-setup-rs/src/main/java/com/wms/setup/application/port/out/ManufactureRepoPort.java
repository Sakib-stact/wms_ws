package com.wms.setup.application.port.out;

import com.wms.setup.infrastructure.adapter.outbound.persistence.manufacture.entity.ManufactureEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface ManufactureRepoPort {

    ManufactureEntity save(ManufactureEntity manufacture);

    Optional<ManufactureEntity> findById(Integer mfId);

    Page<ManufactureEntity> findAll(Pageable pageable);

    Page<ManufactureEntity> search(String searchTerm, Pageable pageable);

    void deleteById(Integer mfId);

    boolean existsByMfCode(String mfCode);
}