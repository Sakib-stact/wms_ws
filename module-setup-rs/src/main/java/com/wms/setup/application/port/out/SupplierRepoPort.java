package com.wms.setup.application.port.out;

import com.wms.setup.infrastructure.adapter.outbound.persistence.supplier.entity.SupplierEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface SupplierRepoPort {

    SupplierEntity save(SupplierEntity supplier);

    Optional<SupplierEntity> findById(Integer supplierId);

    Page<SupplierEntity> findAll(Pageable pageable);

    Page<SupplierEntity> search(String searchTerm, Pageable pageable);

    void deleteById(Integer supplierId);

    boolean existsBySupplierCode(String supplierCode);
}
