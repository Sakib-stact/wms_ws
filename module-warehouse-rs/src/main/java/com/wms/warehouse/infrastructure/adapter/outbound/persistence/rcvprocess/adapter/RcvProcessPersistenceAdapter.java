package com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvprocess.adapter;

import com.wms.warehouse.application.port.out.RcvProcessRepoPort;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvprocess.entity.RcvProcessEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvprocess.repo.RcvProcessJpaRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class RcvProcessPersistenceAdapter implements RcvProcessRepoPort {

    private final RcvProcessJpaRepo jpaRepo;

    @Override
    public RcvProcessEntity save(RcvProcessEntity entity) {
        return jpaRepo.save(entity);
    }

    @Override
    public Optional<RcvProcessEntity> findById(Long processId) {
        return jpaRepo.findById(processId);
    }

    @Override
    public Page<RcvProcessEntity> findAll(Pageable pageable) {
        return jpaRepo.findAll(pageable);
    }

    @Override
    public Page<RcvProcessEntity> search(Long reqId, Pageable pageable) {
        return jpaRepo.search(reqId, pageable);
    }

    @Override
    public void deleteById(Long processId) {
        jpaRepo.deleteById(processId);
    }
}