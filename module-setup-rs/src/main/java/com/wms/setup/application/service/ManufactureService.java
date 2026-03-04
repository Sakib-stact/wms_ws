package com.wms.setup.application.service;

import com.wms.setup.application.port.in.ManufactureUseCase;
import com.wms.setup.application.port.out.CountryRepositoryPort;
import com.wms.setup.application.port.out.ManufactureRepoPort;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.manufacture.ManufactureCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.manufacture.ManufactureResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.manufacture.ManufactureUpdateRequest;
import com.wms.setup.infrastructure.adapter.outbound.persistence.country.entity.Country;
import com.wms.setup.infrastructure.adapter.outbound.persistence.manufacture.entity.ManufactureEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
@Slf4j
public class ManufactureService implements ManufactureUseCase {

    private final ManufactureRepoPort manufactureRepoPort;
    private final CountryRepositoryPort countryRepoPort;

    @Override
    @Transactional
    public ManufactureResponse create(ManufactureCreateRequest request) {

        log.info("Creating manufacture with code: {}", request.getMfCode());

        if (manufactureRepoPort.existsByMfCode(request.getMfCode())) {
            throw new IllegalArgumentException("Manufacture code already exists");
        }

        Country country = countryRepoPort.findById(request.getCountryId())
                .orElseThrow(() -> new IllegalArgumentException("Country not found"));

        ManufactureEntity manufacture = new ManufactureEntity();
        manufacture.setMfCode(request.getMfCode());
        manufacture.setMfName(request.getMfName());
        manufacture.setCountry(country);

        ManufactureEntity saved = manufactureRepoPort.save(manufacture);

        log.info("Manufacture created successfully with ID: {}", saved.getMfId());

        return toResponse(saved);
    }

    @Override
    @Transactional
    public ManufactureResponse update(Integer mfId, ManufactureUpdateRequest request) {

        log.info("Updating manufacture with ID: {}", mfId);

        ManufactureEntity existing = manufactureRepoPort.findById(mfId)
                .orElseThrow(() -> new IllegalArgumentException("Manufacture not found"));

        if (request.getMfCode() != null && !request.getMfCode().isBlank()) {
            existing.setMfCode(request.getMfCode());
        }

        if (request.getMfName() != null && !request.getMfName().isBlank()) {
            existing.setMfName(request.getMfName());
        }

        if (request.getCountryId() != null) {
            Country country = countryRepoPort.findById(request.getCountryId())
                    .orElseThrow(() -> new IllegalArgumentException("Country not found"));
            existing.setCountry(country);
        }

        ManufactureEntity updated = manufactureRepoPort.save(existing);

        log.info("Manufacture updated successfully with ID: {}", mfId);

        return toResponse(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public ManufactureResponse getById(Integer mfId) {

        log.info("Fetching manufacture with ID: {}", mfId);

        ManufactureEntity manufacture = manufactureRepoPort.findById(mfId)
                .orElseThrow(() -> new IllegalArgumentException("Manufacture not found"));

        return toResponse(manufacture);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ManufactureResponse> getAll(Pageable pageable, String searchTerm) {

        log.info("Fetching all manufactures with page: {}, size: {}",
                pageable.getPageNumber(),
                pageable.getPageSize());

        Page<ManufactureEntity> page = (searchTerm == null || searchTerm.isBlank())
                ? manufactureRepoPort.findAll(pageable)
                : manufactureRepoPort.search(searchTerm, pageable);

        return page.map(this::toResponse);
    }

    @Override
    @Transactional
    public void softDelete(Integer mfId) {

        log.info("Deleting manufacture with ID: {}", mfId);

        if (manufactureRepoPort.findById(mfId).isEmpty()) {
            throw new IllegalArgumentException("Manufacture not found");
        }

        manufactureRepoPort.deleteById(mfId);

        log.info("Manufacture deleted successfully with ID: {}", mfId);
    }

    private ManufactureResponse toResponse(ManufactureEntity manufacture) {

        ManufactureResponse response = new ManufactureResponse();
        response.setMfId(manufacture.getMfId());
        response.setMfCode(manufacture.getMfCode());
        response.setMfName(manufacture.getMfName());
        response.setCountryId(manufacture.getCountry().getCountryId());
        response.setCountryName(manufacture.getCountry().getCountryName());
        return response;
    }
}