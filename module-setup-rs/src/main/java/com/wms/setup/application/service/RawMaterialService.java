package com.wms.setup.application.service;

import com.wms.commons.exception.NotFoundException;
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

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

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

        UomEntity samplingUom  = uomJpaRepo.findById(request.getSamplingUomId())
                .orElseThrow(() -> new NotFoundException("UOM not found Id: " + request.getSamplingUomId() ));
        log.info("Sampling UOM: {}", samplingUom.getUomId());

        UomEntity lowStockUom   = uomJpaRepo.findById(request.getLowStockUomId())
                .orElseThrow(() -> new NotFoundException("UOM not found Id: " + request.getLowStockUomId() ));
        log.info("Low Stock UOM: {}", lowStockUom.getUomId());

        RawMaterialEntity entity = new RawMaterialEntity();
        entity.setMaterialCode(request.getMaterialCode().toUpperCase());
        entity.setMaterialName(request.getMaterialName());
        entity.setMaterialType(request.getMaterialType());
        entity.setSamplingQty(request.getSamplingQty());
        entity.setSamplingUom(samplingUom);
        entity.setLowStockUom(lowStockUom);
        entity.setReTestPeriod(request.getReTestPeriod());
        entity.setPeriodIdentifier(request.getPeriodIdentifier());
        entity.setLowStockQty(request.getLowStockQty());
        entity.setPackSize(request.getPackSize());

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

        if (request.getSamplingQty() != null)
            entity.setSamplingQty(request.getSamplingQty());

        if (request.getSamplingUomId() != null) {
            UomEntity samplingUom = uomJpaRepo.findById(request.getSamplingUomId())
                    .orElseThrow(() -> new NotFoundException("UOM not found"));
            entity.setSamplingUom(samplingUom);
        }

        if (request.getLowStockUomId() != null) {
            UomEntity lowStockUom = uomJpaRepo.findById(request.getLowStockUomId())
                    .orElseThrow(() -> new NotFoundException("UOM not found"));
            entity.setLowStockUom(lowStockUom);
        }

        if (request.getReTestPeriod() != null)
            entity.setReTestPeriod(request.getReTestPeriod());

        if (request.getPeriodIdentifier() != null)
            entity.setPeriodIdentifier(request.getPeriodIdentifier());

        if (request.getLowStockQty() != null)
            entity.setLowStockQty(request.getLowStockQty());

        if (request.getPackSize() != null)
            entity.setPackSize(request.getPackSize());

        return toResponse(repoPort.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public RawMaterialResponse getById(Long id,String timezone) {

        log.info("Fetching Raw Material with ID: {}", id);

        RawMaterialEntity entity = repoPort.findById(id)
                .orElseThrow(() -> {
                    log.error("Raw Material not found with ID: {}", id);
                    return new IllegalArgumentException("Material not found");
                });

        return toResponse(entity,timezone);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RawMaterialResponse> getAll(Pageable pageable, String searchTerm,String timezone) {

        log.info("Fetching Raw Material list - page: {}, size: {}",
                pageable.getPageNumber(),
                pageable.getPageSize());

        Page<RawMaterialEntity> page =
                (searchTerm == null || searchTerm.isBlank())
                        ? repoPort.findAll(pageable)
                        : repoPort.search(searchTerm, pageable);

        /*return page.map(this::toResponse);*/
        return page.map(entity -> toResponse(entity, timezone));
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
        response.setSamplingQty(entity.getSamplingQty());
        response.setSamplingUom(entity.getSamplingUom().getUomName());
        response.setLowStockUom(entity.getLowStockUom().getUomName());
        response.setReTestPeriod(entity.getReTestPeriod());
        response.setPeriodIdentifier(entity.getPeriodIdentifier());
        response.setLowStockQty(entity.getLowStockQty());
        response.setPackSize(entity.getPackSize());

        // audit fields
        response.setIsActive(entity.getIsActive());
        response.setEntryBy(entity.getEntryBy());

        return response;
    }

    private RawMaterialResponse toResponse(RawMaterialEntity entity, String timezone) {

        ZoneId clientZone = ZoneId.of(timezone);

        LocalDateTime createdAt = entity.getCreatedAt()
                .atZone(clientZone)
                .toLocalDateTime();

        RawMaterialResponse response = new RawMaterialResponse();
        response.setMaterialId(entity.getMaterialId());
        response.setMaterialCode(entity.getMaterialCode());
        response.setMaterialName(entity.getMaterialName());
        response.setMaterialType(entity.getMaterialType());
        response.setSamplingQty(entity.getSamplingQty());
        response.setSamplingUom(entity.getSamplingUom().getUomName());
        response.setLowStockUom(entity.getLowStockUom().getUomName());
        response.setReTestPeriod(entity.getReTestPeriod());
        response.setPeriodIdentifier(entity.getPeriodIdentifier());
        response.setLowStockQty(entity.getLowStockQty());
        response.setPackSize(entity.getPackSize());

        // audit fields
        response.setIsActive(entity.getIsActive());
        response.setEntryBy(entity.getEntryBy());
        response.setCreatedAt(createdAt);

        return response;
    }
}
