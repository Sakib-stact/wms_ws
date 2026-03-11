package com.wms.warehouse.application.port.out;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvcleaning.entity.RcvCleaningEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface RcvCleaningRepoPort {

    RcvCleaningEntity save(RcvCleaningEntity entity);

    Optional<RcvCleaningEntity> findById(Long cleanId);

    Page<RcvCleaningEntity> findAll(Pageable pageable);

    Page<RcvCleaningEntity> search(String searchTerm, Pageable pageable);

    void deleteById(Long cleanId);
}