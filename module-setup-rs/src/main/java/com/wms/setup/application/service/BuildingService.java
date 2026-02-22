package com.wms.setup.application.service;

import com.wms.setup.application.port.in.BuildingUseCase;
import com.wms.setup.application.port.out.BuildingRepoPort;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.building.BuildingCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.building.BuildingResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.building.BuildingUpdateRequest;
import com.wms.setup.infrastructure.adapter.outbound.persistence.building.entity.BuildingEntity;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
public class BuildingService implements BuildingUseCase {
    private final BuildingRepoPort buildingRepoPort;

    public BuildingService(BuildingRepoPort buildingRepoPort) {
        this.buildingRepoPort = buildingRepoPort;
    }

    @Override
    @Transactional
    public BuildingResponse create(BuildingCreateRequest request) {
        log.info("Creating building with code: {}", request.getBuildingCode());

        if (buildingRepoPort.existsByBuildingCode(request.getBuildingCode())) {
            log.warn("Building with code '{}' already exists", request.getBuildingCode());
            throw new IllegalArgumentException("Building with code '" + request.getBuildingCode() + "' already exists");
        }

        BuildingEntity buildingEntity = BuildingEntity.builder()
                .buildingCode(request.getBuildingCode())
                .buildingName(request.getBuildingName())
                .isActive(mapToEntityEnum(request.getIsActive()))
                .build();

        BuildingEntity savedEntity = buildingRepoPort.save(buildingEntity);
        log.info("Building created successfully with ID: {}", savedEntity.getId());
        return toResponse(savedEntity);
    }

    @Override
    @Transactional
    public BuildingResponse update(Long id, BuildingUpdateRequest request) {
        log.info("Updating building with ID: {}", id);

        BuildingEntity existing = buildingRepoPort.findById(id)
                .orElseThrow(() -> {
                    log.warn("Building not found with ID: {}", id);
                    return new IllegalArgumentException("Building not found with ID: " + id);
                });
        if (request.getBuildingCode() != null) {
           existing.setBuildingCode(request.getBuildingCode());
        }
        if (request.getBuildingName() != null) {
            existing.setBuildingName(request.getBuildingName());
        }
        if (request.getIsActive() != null) {
            existing.setIsActive(request.getIsActive());
        }

        BuildingEntity updated = buildingRepoPort.save(existing);
        log.info("Building updated successfully with ID: {}", id);
        return toResponse(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BuildingResponse> getAll(Pageable pageable) {
        log.info("Fetching all buildings with page: {}, size: {}", pageable.getPageNumber(), pageable.getPageSize());
        return buildingRepoPort.getAll(pageable).map(this::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public BuildingResponse getById(Long id) {
        log.info("Fetching building with ID: {}", id);
        return buildingRepoPort.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> {
                    log.warn("Building not found with ID: {}", id);
                    return new IllegalArgumentException("Building with ID '" + id + "' not found");
                });
    }

    @Override
    @Transactional
    public void softDelete(Long id) {
        log.info("Deleting building with ID: {}", id);
        BuildingEntity existing = buildingRepoPort.findById(id)
                .orElseThrow(() -> {
                    log.warn("Building not found with ID: {}", id);
                    return new IllegalArgumentException("Building not found with ID: " + id);
                });
        buildingRepoPort.deleteById(id);
        log.info("Building with ID: {} deleted successfully", id);
    }

    private BuildingEntity.EnumIsActive mapToEntityEnum(BuildingEntity.EnumIsActive isActive) {
        if (isActive == null) {
            return BuildingEntity.EnumIsActive.ACTIVE;
        }
        return isActive;
    }

    private BuildingResponse toResponse(BuildingEntity building) {
        return BuildingResponse.builder()
                .buildingId(building.getId())
                .buildingCode(building.getBuildingCode())
                .buildingName(building.getBuildingName())
                .isActive(building.getIsActive().name())
                .build();
    }
}