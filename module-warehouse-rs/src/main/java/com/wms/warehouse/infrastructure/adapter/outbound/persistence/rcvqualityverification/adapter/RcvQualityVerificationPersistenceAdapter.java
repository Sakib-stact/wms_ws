package com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvqualityverification.adapter;

import com.wms.warehouse.application.port.out.RcvQualityVerificationRepoPort;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvqualityverification.entity.RcvQualityVerificationEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvqualityverification.repo.RcvQualityVerificationJpaRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class RcvQualityVerificationPersistenceAdapter
        implements RcvQualityVerificationRepoPort {

    private final RcvQualityVerificationJpaRepo jpaRepo;

    @Override
    public RcvQualityVerificationEntity save(RcvQualityVerificationEntity entity) {
        return jpaRepo.save(entity);
    }

    @Override
    public Optional<RcvQualityVerificationEntity> findById(Long qualityVId) {
        return jpaRepo.findById(qualityVId);
    }

    @Override
    public Page<RcvQualityVerificationEntity> findAll(Pageable pageable) {
        return jpaRepo.findAll(pageable);
    }

    @Override
    public Page<RcvQualityVerificationEntity> search(String searchTerm, Pageable pageable) {
        return jpaRepo.search(searchTerm, pageable);
    }

    @Override
    public void deleteById(Long qualityVId) {
        jpaRepo.deleteById(qualityVId);
    }
}