package com.wms.setup.infrastructure.adapter.outbound.persistence.supplier.adapter;

import com.wms.setup.application.port.out.SupplierRepoPort;
import com.wms.setup.infrastructure.adapter.outbound.persistence.supplier.entity.SupplierEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.supplier.repo.SupplierJpaRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class SupplierPersistenceAdapter implements SupplierRepoPort {

    private final SupplierJpaRepo supplierJpaRepo;

    @Override
    public SupplierEntity save(SupplierEntity supplier) {
        return supplierJpaRepo.save(supplier);
    }

    @Override
    public Optional<SupplierEntity> findById(Integer supplierId) {
        return supplierJpaRepo.findById(supplierId);
    }

    @Override
    public Page<SupplierEntity> findAll(Pageable pageable) {
        return supplierJpaRepo.findAll(pageable);
    }

    @Override
    public Page<SupplierEntity> search(String searchTerm, Pageable pageable) {
        return supplierJpaRepo.search(searchTerm, pageable);
    }

    @Override
    public void deleteById(Integer supplierId) {
        supplierJpaRepo.deleteById(supplierId);
    }

    @Override
    public boolean existsBySupplierCode(String supplierCode) {
        return supplierJpaRepo.existsBySupplierCode(supplierCode);
    }
}
