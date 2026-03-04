package com.wms.warehouse.application.port.out;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.requisition.entity.RequisitionEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface RequisitionRepoPort {

    RequisitionEntity save(RequisitionEntity entity);

    Optional<RequisitionEntity> findById(Integer reqId);

    Page<RequisitionEntity> findAll(Pageable pageable);

    Page<RequisitionEntity> search(String searchTerm, Pageable pageable);

    void deleteById(Integer reqId);

    boolean existsByReqNo(String reqNo);
}
