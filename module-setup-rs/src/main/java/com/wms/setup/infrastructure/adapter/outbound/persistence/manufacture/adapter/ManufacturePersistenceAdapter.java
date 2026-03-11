package com.wms.setup.infrastructure.adapter.outbound.persistence.manufacture.adapter;

import com.wms.setup.application.port.out.ManufactureRepoPort;
import com.wms.setup.infrastructure.adapter.outbound.persistence.manufacture.entity.ManufactureEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.manufacture.repo.ManufactureJpaRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ManufacturePersistenceAdapter implements ManufactureRepoPort {

    private final ManufactureJpaRepo manufactureJpaRepo;

    @Override
    public ManufactureEntity save(ManufactureEntity manufacture) {
        return manufactureJpaRepo.save(manufacture);
    }

    @Override
    public Optional<ManufactureEntity> findById(Integer mfId) {
        return manufactureJpaRepo.findById(mfId);
    }

    @Override
    public Page<ManufactureEntity> findAll(Pageable pageable) {
        return manufactureJpaRepo.findAll(pageable);
    }

    @Override
    public Page<ManufactureEntity> search(String searchTerm, Pageable pageable) {
        return manufactureJpaRepo.search(searchTerm, pageable);
    }

    @Override
    public void deleteById(Integer mfId) {
        manufactureJpaRepo.deleteById(mfId);
    }

    @Override
    public boolean existsByMfCode(String mfCode) {
        return manufactureJpaRepo.existsByMfCode(mfCode);
    }
}