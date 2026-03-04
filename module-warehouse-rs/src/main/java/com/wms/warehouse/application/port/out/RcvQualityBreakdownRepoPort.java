package com.wms.warehouse.application.port.out;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvqualitybreakdown.entity.RcvQualityBreakdownEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface RcvQualityBreakdownRepoPort {

    RcvQualityBreakdownEntity save(RcvQualityBreakdownEntity entity);

    Optional<RcvQualityBreakdownEntity> findById(Long breakdownId);

    Page<RcvQualityBreakdownEntity> findAll(Pageable pageable);

    Page<RcvQualityBreakdownEntity> search(String searchTerm, Pageable pageable);

    void deleteById(Long breakdownId);
}