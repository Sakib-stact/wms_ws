package com.wms.warehouse.application.port.out;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.noncompliance.entity.NonComplianceEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface NonComplianceRepoPort {

    NonComplianceEntity save(NonComplianceEntity entity);

    Optional<NonComplianceEntity> findById(Long ncId);

    Page<NonComplianceEntity> findAll(Pageable pageable);

    Page<NonComplianceEntity> search(String searchTerm, Pageable pageable);

    void deleteById(Long ncId);

    boolean existsByNcCode(String ncCode);
}