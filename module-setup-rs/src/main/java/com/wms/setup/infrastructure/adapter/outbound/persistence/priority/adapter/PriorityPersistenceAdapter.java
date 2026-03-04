package com.wms.setup.infrastructure.adapter.outbound.persistence.priority.adapter;

import com.wms.setup.application.port.out.PriorityRepoPort;
import com.wms.setup.infrastructure.adapter.outbound.persistence.priority.entity.PriorityEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.priority.repo.PriorityJpaRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class PriorityPersistenceAdapter implements PriorityRepoPort {

    private final PriorityJpaRepo priorityJpaRepo;

    @Override
    public PriorityEntity save(PriorityEntity priority) {
        return priorityJpaRepo.save(priority);
    }

    @Override
    public Optional<PriorityEntity> findById(Integer priorityId) {
        return priorityJpaRepo.findById(priorityId);
    }

    @Override
    public Page<PriorityEntity> findAll(Pageable pageable) {
        return priorityJpaRepo.findAll(pageable);
    }

    @Override
    public Page<PriorityEntity> search(String searchTerm, Pageable pageable) {
        return priorityJpaRepo.search(searchTerm, pageable);
    }

    @Override
    public void deleteById(Integer priorityId) {
        priorityJpaRepo.deleteById(priorityId);
    }

    @Override
    public boolean existsByPriorityCode(String priorityCode) {
        return priorityJpaRepo.existsByPriorityCode(priorityCode);
    }
}
