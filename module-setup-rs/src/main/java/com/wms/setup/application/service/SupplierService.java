package com.wms.setup.application.service;

import com.wms.setup.application.port.in.SupplierUseCase;
import com.wms.setup.application.port.out.CountryRepositoryPort;
import com.wms.setup.application.port.out.SupplierRepoPort;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.supplier.SupplierCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.supplier.SupplierResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.supplier.SupplierUpdateRequest;
import com.wms.setup.infrastructure.adapter.outbound.persistence.country.entity.Country;
import com.wms.setup.infrastructure.adapter.outbound.persistence.supplier.entity.SupplierEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
@Slf4j
public class SupplierService implements SupplierUseCase {

    private final SupplierRepoPort supplierRepoPort;
    private final CountryRepositoryPort countryRepoPort;

    @Override
    @Transactional
    public SupplierResponse create(SupplierCreateRequest request) {

        log.info("Creating supplier with code: {}", request.getSupplierCode());

        // Validate unique supplier code
        if (supplierRepoPort.existsBySupplierCode(request.getSupplierCode())) {
            throw new IllegalArgumentException("Supplier code already exists");
        }

        Country country = countryRepoPort.findById(request.getCountryId())
                .orElseThrow(() -> new IllegalArgumentException("Country not found"));

        SupplierEntity supplier = new SupplierEntity();

        supplier.setSupplierCode(request.getSupplierCode());
        supplier.setSupplierName(request.getSupplierName());
        supplier.setCountry(country);

        supplier.setContactPerson(request.getContactPerson());
        supplier.setContactNumber(request.getContactNumber());
        supplier.setEmailAddress(request.getEmailAddress());
        supplier.setSupplierAddress(request.getSupplierAddress());

        SupplierEntity saved = supplierRepoPort.save(supplier);

        log.info("Supplier created successfully with ID: {}", saved.getSupplierId());

        return toResponse(saved);
    }

    @Override
    @Transactional
    public SupplierResponse update(Integer supplierId, SupplierUpdateRequest request) {

        log.info("Updating supplier with ID: {}", supplierId);

        SupplierEntity existing = supplierRepoPort.findById(supplierId)
                .orElseThrow(() -> new IllegalArgumentException("Supplier not found"));

        if (request.getSupplierName() != null)
            existing.setSupplierName(request.getSupplierName());

        if (request.getCountryId() != null) {
            Country country = countryRepoPort.findById(request.getCountryId())
                    .orElseThrow(() -> new IllegalArgumentException("Country not found"));
            existing.setCountry(country);
        }

        if(request.getContactPerson() != null)
            existing.setContactPerson(request.getContactPerson());

        if(request.getContactNumber() != null)
            existing.setContactNumber(request.getContactNumber());

        if(request.getEmailAddress() != null)
            existing.setEmailAddress(request.getEmailAddress());

        if(request.getSupplierAddress() != null)
            existing.setSupplierAddress(request.getSupplierAddress());

        SupplierEntity updated = supplierRepoPort.save(existing);

        log.info("Supplier updated successfully with ID: {}", supplierId);

        return toResponse(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public SupplierResponse getById(Integer supplierId) {

        log.info("Fetching supplier with ID: {}", supplierId);

        SupplierEntity supplier = supplierRepoPort.findById(supplierId)
                .orElseThrow(() -> new IllegalArgumentException("Supplier not found"));

        return toResponse(supplier);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<SupplierResponse> getAll(Pageable pageable, String searchTerm) {

        log.info("Fetching all suppliers with page: {}, size: {}",
                pageable.getPageNumber(),
                pageable.getPageSize());

        Page<SupplierEntity> page = (searchTerm == null || searchTerm.isBlank())
                ? supplierRepoPort.findAll(pageable)
                : supplierRepoPort.search(searchTerm, pageable);

        return page.map(this::toResponse);
    }

    @Override
    @Transactional
    public void softDelete(Integer supplierId) {

        log.info("Deleting supplier with ID: {}", supplierId);

        if (supplierRepoPort.findById(supplierId).isEmpty()) {
            throw new IllegalArgumentException("Supplier not found");
        }

        supplierRepoPort.deleteById(supplierId);

        log.info("Supplier deleted successfully with ID: {}", supplierId);
    }

    private SupplierResponse toResponse(SupplierEntity supplier) {

        SupplierResponse response = new SupplierResponse();

        response.setSupplierId(supplier.getSupplierId());
        response.setSupplierCode(supplier.getSupplierCode());
        response.setSupplierName(supplier.getSupplierName());

        response.setContactPerson(supplier.getContactPerson());
        response.setContactNumber(supplier.getContactNumber());
        response.setEmailAddress(supplier.getEmailAddress());
        response.setSupplierAddress(supplier.getSupplierAddress());

        response.setCountryId(supplier.getCountry().getCountryId());
        response.setCountryName(supplier.getCountry().getCountryName());

        // audit fields
        response.setEntryBy(supplier.getEntryBy());
        response.setCreatedAt(supplier.getCreatedAt());

        return response;
    }
}
