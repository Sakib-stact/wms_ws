package com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvdocverification.adapter;

import com.wms.warehouse.application.port.out.RcvDocVerificationRepoPort;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvdocverification.entity.RcvDocVerificationEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvdocverification.repo.RcvDocVerificationJpaRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class RcvDocVerificationPersistenceAdapter implements RcvDocVerificationRepoPort {

    private final RcvDocVerificationJpaRepo jpaRepo;

    @Override
    public RcvDocVerificationEntity save(RcvDocVerificationEntity entity) {
        return jpaRepo.save(entity);
    }

    @Override
    public Optional<RcvDocVerificationEntity> findById(Long id) {
        return jpaRepo.findById(id);
    }

    @Override
    public Page<RcvDocVerificationEntity> findAll(Pageable pageable) {
        return jpaRepo.findAll(pageable);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepo.deleteById(id);
    }
}