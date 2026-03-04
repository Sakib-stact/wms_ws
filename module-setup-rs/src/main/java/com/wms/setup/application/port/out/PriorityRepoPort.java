package com.wms.setup.application.port.out;

import com.wms.setup.infrastructure.adapter.outbound.persistence.priority.entity.PriorityEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface PriorityRepoPort {

    PriorityEntity save(PriorityEntity priority);

    Optional<PriorityEntity> findById(Integer priorityId);

    Page<PriorityEntity> findAll(Pageable pageable);

    Page<PriorityEntity> search(String searchTerm, Pageable pageable);

    void deleteById(Integer priorityId);

    boolean existsByPriorityCode(String priorityCode);
}