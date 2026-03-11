package com.wms.setup.application.service;

import com.wms.setup.application.port.in.UomUseCase;
import com.wms.setup.application.port.out.UomRepoPort;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.uom.*;
import com.wms.setup.infrastructure.adapter.outbound.persistence.uom.entity.UomEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class UomService implements UomUseCase {

    private final UomRepoPort repoPort;

    @Override
    @Transactional
    public UomResponse create(UomCreateRequest request) {

        log.info("Creating UOM with code: {}", request.getUomCode());

        if (repoPort.existsByUomCode(request.getUomCode())) {
            throw new IllegalArgumentException("UOM code already exists");
        }

        UomEntity entity = new UomEntity();
        entity.setUomCode(request.getUomCode().toUpperCase());
        entity.setUomName(request.getUomName());
        entity.setUomShortCode(request.getUomShortCode());
        entity.setIsActive(1);

        UomEntity saved = repoPort.save(entity);

        log.info("UOM created successfully with ID: {}", saved.getUomId());

        return toResponse(saved);
    }

    @Override
    @Transactional
    public UomResponse update(Integer uomId, UomUpdateRequest request) {

        log.info("Updating UOM with ID: {}", uomId);

        UomEntity existing = repoPort.findById(uomId)
                .orElseThrow(() -> new IllegalArgumentException("UOM not found"));

        if (request.getUomCode() != null && !request.getUomCode().isBlank()) {
            existing.setUomCode(request.getUomCode().toUpperCase());
        }

        if (request.getUomName() != null && !request.getUomName().isBlank()) {
            existing.setUomName(request.getUomName());
        }

        if (request.getUomShortCode() != null && !request.getUomShortCode().isBlank()) {
            existing.setUomShortCode(request.getUomShortCode());
        }

        log.info("UOM updated successfully with ID: {}", uomId);

        return toResponse(repoPort.save(existing));
    }

    @Override
    @Transactional(readOnly = true)
    public UomResponse getById(Integer uomId) {

        log.info("Fetching UOM with ID: {}", uomId);

        UomEntity entity = repoPort.findById(uomId)
                .orElseThrow(() -> new IllegalArgumentException("UOM not found"));

        return toResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UomResponse> getAll(Pageable pageable, String searchTerm) {

        log.info("Fetching UOM list | page={} | size={}",
                pageable.getPageNumber(),
                pageable.getPageSize());

        Page<UomEntity> page =
                (searchTerm == null || searchTerm.isBlank())
                        ? repoPort.findAll(pageable)
                        : repoPort.search(searchTerm, pageable);

        return page.map(this::toResponse);
    }

    @Override
    @Transactional
    public void softDelete(Integer uomId) {

        log.info("Attempting to soft delete UOM with id={}", uomId);

        UomEntity existing = repoPort.findById(uomId)
                .orElseThrow(() -> new IllegalArgumentException("UOM not found"));

        log.info("Deleting UOM with ID: {}", uomId);
        repoPort.deleteById(uomId);
    }

    private UomResponse toResponse(UomEntity entity) {

        UomResponse response = new UomResponse();
        response.setUomId(entity.getUomId());
        response.setUomCode(entity.getUomCode());
        response.setUomName(entity.getUomName());
        response.setUomShortCode(entity.getUomShortCode());

        // audit fields
        response.setIsActive(entity.getIsActive());
        response.setEntryBy(entity.getEntryBy());
        response.setCreatedAt(entity.getCreatedAt());

        return response;
    }
}