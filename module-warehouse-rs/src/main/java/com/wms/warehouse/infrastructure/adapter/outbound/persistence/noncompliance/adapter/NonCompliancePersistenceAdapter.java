package com.wms.warehouse.infrastructure.adapter.outbound.persistence.noncompliance.adapter;

import com.wms.warehouse.application.port.out.NonComplianceRepoPort;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.noncompliance.entity.NonComplianceEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.noncompliance.repo.NonComplianceJpaRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class NonCompliancePersistenceAdapter implements NonComplianceRepoPort {

    private final NonComplianceJpaRepo jpaRepo;

    @Override
    public NonComplianceEntity save(NonComplianceEntity entity) {
        return jpaRepo.save(entity);
    }

    @Override
    public Optional<NonComplianceEntity> findById(Long ncId) {
        return jpaRepo.findById(ncId);
    }

    @Override
    public Page<NonComplianceEntity> findAll(Pageable pageable) {
        return jpaRepo.findAll(pageable);
    }

    @Override
    public Page<NonComplianceEntity> search(String searchTerm, Pageable pageable) {
        return jpaRepo.search(searchTerm, pageable);
    }

    @Override
    public void deleteById(Long ncId) {
        jpaRepo.deleteById(ncId);
    }

    @Override
    public boolean existsByNcCode(String ncCode) {
        return jpaRepo.existsByNcCode(ncCode);
    }
}
