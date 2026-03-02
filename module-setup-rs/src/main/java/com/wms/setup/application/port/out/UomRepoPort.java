package com.wms.setup.application.port.out;

import com.wms.setup.infrastructure.adapter.outbound.persistence.uom.entity.UomEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface UomRepoPort {

    UomEntity save(UomEntity entity);

    Optional<UomEntity> findById(Integer uomId);

    Page<UomEntity> findAll(Pageable pageable);

    Page<UomEntity> search(String searchTerm, Pageable pageable);

    void deleteById(Integer uomId);

    boolean existsByUomCode(String uomCode);
}