package com.wms.warehouse.application.port.out;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvqualityverification.entity.RcvQualityVerificationEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface RcvQualityVerificationRepoPort {

    RcvQualityVerificationEntity save(RcvQualityVerificationEntity entity);

    Optional<RcvQualityVerificationEntity> findById(Long qualityVId);

    Page<RcvQualityVerificationEntity> findAll(Pageable pageable);

    Page<RcvQualityVerificationEntity> search(String searchTerm, Pageable pageable);

    void deleteById(Long qualityVId);
}