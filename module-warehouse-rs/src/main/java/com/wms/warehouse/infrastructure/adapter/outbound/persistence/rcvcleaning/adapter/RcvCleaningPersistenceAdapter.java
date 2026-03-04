package com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvcleaning.adapter;

import com.wms.warehouse.application.port.out.RcvCleaningRepoPort;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvcleaning.entity.RcvCleaningEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvcleaning.repo.RcvCleaningJpaRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class RcvCleaningPersistenceAdapter implements RcvCleaningRepoPort {

    private final RcvCleaningJpaRepo jpaRepo;

    @Override
    public RcvCleaningEntity save(RcvCleaningEntity entity) {
        return jpaRepo.save(entity);
    }

    @Override
    public Optional<RcvCleaningEntity> findById(Long cleanId) {
        return jpaRepo.findById(cleanId);
    }

    @Override
    public Page<RcvCleaningEntity> findAll(Pageable pageable) {
        return jpaRepo.findAll(pageable);
    }

    @Override
    public Page<RcvCleaningEntity> search(String searchTerm, Pageable pageable) {
        return jpaRepo.search(searchTerm, pageable);
    }

    @Override
    public void deleteById(Long cleanId) {
        jpaRepo.deleteById(cleanId);
    }
}