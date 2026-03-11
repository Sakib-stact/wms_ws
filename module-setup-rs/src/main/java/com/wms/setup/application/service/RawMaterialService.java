package com.wms.setup.application.service;

import com.wms.setup.application.port.in.RawMaterialUseCase;
import com.wms.setup.application.port.out.RawMaterialRepoPort;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.rawmaterial.RawMaterialCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.rawmaterial.RawMaterialResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.rawmaterial.RawMaterialUpdateRequest;
import com.wms.setup.infrastructure.adapter.outbound.persistence.rawmaterial.entity.RawMaterialEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.uom.entity.UomEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.uom.repo.UomJpaRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class RawMaterialService implements RawMaterialUseCase {

    private final RawMaterialRepoPort repoPort;
    private final UomJpaRepo uomJpaRepo;

    @Override
    @Transactional
    public RawMaterialResponse create(RawMaterialCreateRequest request) {

        log.info("Creating RawMaterial with code: {}", request.getMaterialCode());

        if (repoPort.existsByMaterialCode(request.getMaterialCode())) {
            throw new IllegalArgumentException("Material code already exists");
        }

        UomEntity uom = uomJpaRepo.findById(request.getUomId())
                .orElseThrow(() -> new IllegalArgumentException("UOM not found"));

        RawMaterialEntity entity = new RawMaterialEntity();
        entity.setMaterialCode(request.getMaterialCode().toUpperCase());
        entity.setMaterialName(request.getMaterialName());
        entity.setMaterialType(request.getMaterialType());
        entity.setMinSampleQty(request.getMinSampleQty());
        entity.setUom(uom);
        entity.setReTestPeriod(request.getReTestPeriod());
        entity.setPeriodIdentifier(request.getPeriodIdentifier());
        entity.setLowStockAlertQty(request.getLowStockAlertQty());
        entity.setPackSize(request.getPackSize());
        entity.setIsActive(1);

        RawMaterialEntity saved = repoPort.save(entity);

        log.info("RawMaterial created with ID: {}", saved.getMaterialId());

        return toResponse(saved);
    }

    @Override
    @Transactional
    public RawMaterialResponse update(Long id, RawMaterialUpdateRequest request) {

        RawMaterialEntity entity = repoPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Material not found"));

        if (request.getMaterialCode() != null)
            entity.setMaterialCode(request.getMaterialCode());

        if (request.getMaterialName() != null)
            entity.setMaterialName(request.getMaterialName());

        if (request.getMaterialType() != null)
            entity.setMaterialType(request.getMaterialType());

        if (request.getMinSampleQty() != null)
            entity.setMinSampleQty(request.getMinSampleQty());

        if (request.getUomId() != null) {
            UomEntity uom = uomJpaRepo.findById(request.getUomId())
                    .orElseThrow(() -> new IllegalArgumentException("UOM not found"));
            entity.setUom(uom);
        }

        if (request.getReTestPeriod() != null)
            entity.setReTestPeriod(request.getReTestPeriod());

        if (request.getPeriodIdentifier() != null)
            entity.setPeriodIdentifier(request.getPeriodIdentifier());

        if (request.getLowStockAlertQty() != null)
            entity.setLowStockAlertQty(request.getLowStockAlertQty());

        if (request.getPackSize() != null)
            entity.setPackSize(request.getPackSize());

        return toResponse(repoPort.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public RawMaterialResponse getById(Long id) {

        log.info("Fetching Raw Material with ID: {}", id);

        RawMaterialEntity entity = repoPort.findById(id)
                .orElseThrow(() -> {
                    log.error("Raw Material not found with ID: {}", id);
                    return new IllegalArgumentException("Material not found");
                });

        return toResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RawMaterialResponse> getAll(Pageable pageable, String searchTerm) {

        log.info("Fetching Raw Material list - page: {}, size: {}",
                pageable.getPageNumber(),
                pageable.getPageSize());

        Page<RawMaterialEntity> page =
                (searchTerm == null || searchTerm.isBlank())
                        ? repoPort.findAll(pageable)
                        : repoPort.search(searchTerm, pageable);

        return page.map(this::toResponse);
    }

    @Override
    @Transactional
    public void softDelete(Long id) {

        log.info("Attempting to delete Raw Material with ID: {}", id);

        if (repoPort.findById(id).isEmpty()) {
            log.error("Raw Material not found for deletion with ID: {}", id);
            throw new IllegalArgumentException("Material not found");
        }

        repoPort.deleteById(id);

        log.info("Raw Material deleted successfully with ID: {}", id);
    }

    private RawMaterialResponse toResponse(RawMaterialEntity entity) {

        RawMaterialResponse response = new RawMaterialResponse();
        response.setMaterialId(entity.getMaterialId());
        response.setMaterialCode(entity.getMaterialCode());
        response.setMaterialName(entity.getMaterialName());
        response.setMaterialType(entity.getMaterialType());
        response.setMinSampleQty(entity.getMinSampleQty());
        response.setUomId(entity.getUom().getUomId());
        response.setUomCode(entity.getUom().getUomCode());
        response.setReTestPeriod(entity.getReTestPeriod());
        response.setPeriodIdentifier(entity.getPeriodIdentifier());
        response.setLowStockAlertQty(entity.getLowStockAlertQty());
        response.setPackSize(entity.getPackSize());

        // audit fields
        response.setIsActive(entity.getIsActive());
        response.setEntryBy(entity.getEntryBy());
        response.setCreatedAt(entity.getCreatedAt());

        return response;
    }
}
