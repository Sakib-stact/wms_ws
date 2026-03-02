package com.wms.warehouse.infrastructure.adapter.outbound.persistence.requisition.adapter;

import com.wms.warehouse.application.port.out.RequisitionRepoPort;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.requisition.entity.RequisitionEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.requisition.repo.RequisitionJpaRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class RequisitionPersistenceAdapter implements RequisitionRepoPort {

    private final RequisitionJpaRepo jpaRepo;

    @Override
    public RequisitionEntity save(RequisitionEntity entity) {
        return jpaRepo.save(entity);
    }

    @Override
    public Optional<RequisitionEntity> findById(Integer reqId) {
        return jpaRepo.findById(reqId);
    }

    @Override
    public Page<RequisitionEntity> findAll(Pageable pageable) {
        return jpaRepo.findAll(pageable);
    }

    @Override
    public Page<RequisitionEntity> search(String searchTerm, Pageable pageable) {
        return jpaRepo.search(searchTerm, pageable);
    }

    @Override
    public void deleteById(Integer reqId) {
        jpaRepo.deleteById(reqId);
    }

    @Override
    public boolean existsByReqNo(String reqNo) {
        return jpaRepo.existsByReqNoAndIsActive(reqNo, 1);
    }
}
