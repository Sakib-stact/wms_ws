package com.wms.setup.application.port.out;

import com.wms.setup.infrastructure.adapter.outbound.persistence.rawmaterial.entity.RawMaterialEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface RawMaterialRepoPort {

    RawMaterialEntity save(RawMaterialEntity entity);

    Optional<RawMaterialEntity> findById(Long materialId);

    Page<RawMaterialEntity> findAll(Pageable pageable);

    Page<RawMaterialEntity> search(String searchTerm, Pageable pageable);

    void deleteById(Long materialId);

    boolean existsByMaterialCode(String materialCode);
}