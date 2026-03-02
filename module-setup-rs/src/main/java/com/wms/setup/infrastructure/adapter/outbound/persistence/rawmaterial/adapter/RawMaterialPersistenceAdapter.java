package com.wms.setup.infrastructure.adapter.outbound.persistence.rawmaterial.adapter;

import com.wms.setup.application.port.out.RawMaterialRepoPort;
import com.wms.setup.infrastructure.adapter.outbound.persistence.rawmaterial.entity.RawMaterialEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.rawmaterial.repo.RawMaterialJpaRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class RawMaterialPersistenceAdapter implements RawMaterialRepoPort {

    private final RawMaterialJpaRepo jpaRepo;

    @Override
    public RawMaterialEntity save(RawMaterialEntity entity) {
        return jpaRepo.save(entity);
    }

    @Override
    public Optional<RawMaterialEntity> findById(Long materialId) {
        return jpaRepo.findById(materialId);
    }

    @Override
    public Page<RawMaterialEntity> findAll(Pageable pageable) {
        return jpaRepo.findAll(pageable);
    }

    @Override
    public Page<RawMaterialEntity> search(String searchTerm, Pageable pageable) {
        return jpaRepo.search(searchTerm, pageable);
    }

    @Override
    public void deleteById(Long materialId) {
        jpaRepo.deleteById(materialId);
    }

    @Override
    public boolean existsByMaterialCode(String materialCode) {
        return jpaRepo.existsByMaterialCode(materialCode);
    }
}