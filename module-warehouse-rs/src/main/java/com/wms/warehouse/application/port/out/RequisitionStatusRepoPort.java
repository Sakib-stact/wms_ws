package com.wms.warehouse.application.port.out;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.requisitionstatus.entity.RequisitionStatusEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface RequisitionStatusRepoPort {

    RequisitionStatusEntity save(RequisitionStatusEntity entity);

    Optional<RequisitionStatusEntity> findById(Long reqStatusId);

    Page<RequisitionStatusEntity> findAll(Pageable pageable);

    Page<RequisitionStatusEntity> search(String searchTerm, Pageable pageable);

    void deleteById(Long reqStatusId);
}
