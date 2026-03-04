package com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvqualitybreakdown.adapter;

import com.wms.warehouse.application.port.out.RcvQualityBreakdownRepoPort;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvqualitybreakdown.entity.RcvQualityBreakdownEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvqualitybreakdown.repo.RcvQualityBreakdownJpaRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class RcvQualityBreakdownPersistenceAdapter
        implements RcvQualityBreakdownRepoPort {

    private final RcvQualityBreakdownJpaRepo jpaRepo;

    @Override
    public RcvQualityBreakdownEntity save(RcvQualityBreakdownEntity entity) {
        return jpaRepo.save(entity);
    }

    @Override
    public Optional<RcvQualityBreakdownEntity> findById(Long breakdownId) {
        return jpaRepo.findById(breakdownId);
    }

    @Override
    public Page<RcvQualityBreakdownEntity> findAll(Pageable pageable) {
        return jpaRepo.findAll(pageable);
    }

    @Override
    public Page<RcvQualityBreakdownEntity> search(String searchTerm, Pageable pageable) {
        return jpaRepo.search(searchTerm, pageable);
    }

    @Override
    public void deleteById(Long breakdownId) {
        jpaRepo.deleteById(breakdownId);
    }
}