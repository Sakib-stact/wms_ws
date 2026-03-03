package com.wms.warehouse.application.port.out;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvdocverification.entity.RcvDocVerificationEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface RcvDocVerificationRepoPort {

    RcvDocVerificationEntity save(RcvDocVerificationEntity entity);

    Optional<RcvDocVerificationEntity> findById(Long id);

    Page<RcvDocVerificationEntity> findAll(Pageable pageable);

    void deleteById(Long id);
}