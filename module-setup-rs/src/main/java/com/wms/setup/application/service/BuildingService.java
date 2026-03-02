package com.wms.setup.application.service;

import com.wms.setup.application.port.in.BuildingUseCase;
import com.wms.setup.application.port.out.BuildingRepoPort;
import com.wms.setup.application.port.out.FloorRepoPort;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.building.BuildingCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.building.BuildingResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.building.BuildingUpdateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.mapper.BuildingMapper;
import com.wms.setup.infrastructure.adapter.outbound.persistence.building.entity.BuildingEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.floor.entity.FloorEntity;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.IntStream;

@Slf4j
@Service
public class BuildingService implements BuildingUseCase {
    private final BuildingRepoPort buildingRepoPort;
    private final BuildingMapper buildingMapper;
    private final FloorRepoPort floorRepoPort;

    public BuildingService(BuildingRepoPort buildingRepoPort, BuildingMapper buildingMapper, FloorRepoPort floorRepoPort) {
        this.buildingRepoPort = buildingRepoPort;
        this.buildingMapper = buildingMapper;
        this.floorRepoPort = floorRepoPort;
    }

    @Override
    @Transactional
    public BuildingResponse create(BuildingCreateRequest request) {
        log.info("Creating building with code: {}", request.buildingCode());

        if (buildingRepoPort.existsByBuildingCode(request.buildingCode())) {
            log.warn("Building with code '{}' already exists", request.buildingCode());
            throw new IllegalArgumentException("Building with code '" + request.buildingCode() + "' already exists");
        }

        BuildingEntity buildingEntity = buildingMapper.toEntity(request);
        BuildingEntity savedEntity = buildingRepoPort.save(buildingEntity);

        // Auto-generate floor shells
        if (request.numberOfFloors() != null && request.numberOfFloors() > 0) {
            List<FloorEntity> floors = IntStream.rangeClosed(1, request.numberOfFloors())
                    .mapToObj(i -> FloorEntity.builder()
                            .floorCode(savedEntity.getBuildingCode() + "-L" + i)
                            .floorName("Level " + i)
                            .building(savedEntity)
                            .build())
                    .toList();
            floorRepoPort.saveAll(floors);
            log.info("Auto-generated {} floors for building ID: {}", floors.size(), savedEntity.getId());
        }

        log.info("Building created successfully with ID: {}", savedEntity.getId());
        return buildingMapper.toResponse(savedEntity);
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
        if (request.buildingCode() != null) {
           existing.setBuildingCode(request.buildingCode());
        }
        if (request.buildingName() != null) {
            existing.setBuildingName(request.buildingName());
        }
        if (request.isActive()>-1) {
            existing.setIsActive(request.isActive());
        }

        BuildingEntity updated = buildingRepoPort.save(existing);
        log.info("Building updated successfully with ID: {}", id);
        return buildingMapper.toResponse(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BuildingResponse> getAll(Pageable pageable) {
        log.info("Fetching all buildings with page: {}, size: {}", pageable.getPageNumber(), pageable.getPageSize());
        return buildingRepoPort.getAll(pageable).map(buildingMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public BuildingResponse getById(Long id) {
        log.info("Fetching building with ID: {}", id);
        return buildingRepoPort.findById(id)
                .map(buildingMapper::toResponse)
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


}