package com.wms.setup.application.service;

import com.wms.setup.application.port.in.FloorUseCase;
import com.wms.setup.application.port.out.BuildingRepoPort;
import com.wms.setup.application.port.out.FloorRepoPort;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor.FloorCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor.FloorResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor.FloorUpdateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.mapper.FloorMapper;
import com.wms.setup.infrastructure.adapter.outbound.persistence.building.entity.BuildingEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.floor.entity.FloorEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;



@Slf4j
@Service
@RequiredArgsConstructor
public class FloorService implements FloorUseCase {

    private final FloorRepoPort floorRepoPort;
    private final BuildingRepoPort buildingRepoPort;
    private final FloorMapper floorMapper;

    @Override
    @Transactional
    public FloorResponse create(FloorCreateRequest request) {
        log.info("Creating floor for building ID: {}", request.buildingId());

        BuildingEntity building = buildingRepoPort.findById(request.buildingId())
                .orElseThrow(() -> new IllegalArgumentException("Building not found with ID: " + request.buildingId()));

        // Determine next floor number for this building
        FloorEntity existingFloors = floorRepoPort.findAllByFloorNameAndBuildingId(request.buildingId(), request.floorName());

        if(request.floorLength()!=null){
            existingFloors.setFloorLength(request.floorLength());
        }
        if(request.floorWidth()!=null){
            existingFloors.setFloorWidth(request.floorWidth());
        }
        if(request.floorHeight()!=null){
            existingFloors.setFloorHeight(request.floorHeight());
        }
        if(request.floorArea()!=null){
            existingFloors.setFloorArea(request.floorArea());
        }
        if(request.numberOfRooms()!=null&& request.numberOfRooms() > 0){
            existingFloors.setNumberOfRooms(request.numberOfRooms());

            // Auto-generate rooms if numberOfRooms provided
        }

        FloorEntity saved = floorRepoPort.save(existingFloors);

        log.info("Floor created with ID: {} and code: {}", saved.getFloorId(), saved.getFloorCode());
        return floorMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public FloorResponse update(Long floorId, FloorUpdateRequest request) {
        log.info("Updating floor with ID: {}", floorId);

        FloorEntity existing = floorRepoPort.findById(floorId)
                .orElseThrow(() -> new IllegalArgumentException("Floor not found with ID: " + floorId));

        Integer previousRoomCount = existing.getNumberOfRooms();
        floorMapper.updateEntity(request, existing);
        FloorEntity updated = floorRepoPort.save(existing);

        // Auto-generate new rooms if numberOfRooms increased
        Integer newRoomCount = updated.getNumberOfRooms();
        if (newRoomCount != null && (previousRoomCount == null || newRoomCount > previousRoomCount)) {


            // autoGenerateRooms(updated);


        }

        log.info("Floor updated successfully with ID: {}", floorId);
        return floorMapper.toResponse(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public FloorResponse getById(Long floorId) {
        return floorRepoPort.findById(floorId)
                .map(floorMapper::toResponse)
                .orElseThrow(() -> new IllegalArgumentException("Floor not found with ID: " + floorId));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<FloorResponse> getAll(Pageable pageable) {
        return floorRepoPort.findAll(pageable).map(floorMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<FloorResponse> getAllByBuilding(Long buildingId, Pageable pageable) {
        return floorRepoPort.findAllByBuildingId(buildingId, pageable).map(floorMapper::toResponse);
    }

    @Override
    @Transactional
    public void softDelete(Long floorId) {
        floorRepoPort.findById(floorId)
                .orElseThrow(() -> new IllegalArgumentException("Floor not found with ID: " + floorId));
        floorRepoPort.deleteById(floorId);
        log.info("Floor deleted with ID: {}", floorId);
    }
}