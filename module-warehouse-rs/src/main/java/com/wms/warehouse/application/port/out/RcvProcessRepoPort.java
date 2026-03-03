package com.wms.warehouse.application.port.out;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvprocess.entity.RcvProcessEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface RcvProcessRepoPort {

    RcvProcessEntity save(RcvProcessEntity entity);

    Optional<RcvProcessEntity> findById(Long processId);

    Page<RcvProcessEntity> findAll(Pageable pageable);

    Page<RcvProcessEntity> search(Long reqId, Pageable pageable);

    void deleteById(Long processId);
}
