package com.wms.warehouse.infrastructure.adapter.outbound.persistence.requisitionstatus.adapter;

import com.wms.warehouse.application.port.out.RequisitionStatusRepoPort;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.requisitionstatus.entity.RequisitionStatusEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.requisitionstatus.repo.RequisitionStatusJpaRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class RequisitionStatusPersistenceAdapter implements RequisitionStatusRepoPort {

    private final RequisitionStatusJpaRepo jpaRepo;

    @Override
    public RequisitionStatusEntity save(RequisitionStatusEntity entity) {
        return jpaRepo.save(entity);
    }

    @Override
    public Optional<RequisitionStatusEntity> findById(Long reqStatusId) {
        return jpaRepo.findById(reqStatusId);
    }

    @Override
    public Page<RequisitionStatusEntity> findAll(Pageable pageable) {
        return jpaRepo.findAll(pageable);
    }

    @Override
    public Page<RequisitionStatusEntity> search(String searchTerm, Pageable pageable) {
        return jpaRepo.search(searchTerm, pageable);
    }

    @Override
    public void deleteById(Long reqStatusId) {
        jpaRepo.deleteById(reqStatusId);
    }
}
