package com.wms.setup.infrastructure.adapter.outbound.persistence.floor.adapter;

import com.wms.setup.application.port.out.FloorRepoPort;
import com.wms.setup.infrastructure.adapter.outbound.persistence.floor.entity.FloorEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.floor.repo.FloorJpaRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class FloorPersistenceAdapter implements FloorRepoPort {

    private final FloorJpaRepo floorJpaRepo;

    @Override
    public FloorEntity save(FloorEntity floor) {
        return floorJpaRepo.save(floor);
    }

    @Override
    public List<FloorEntity> saveAll(List<FloorEntity> floors) {
        return floorJpaRepo.saveAll(floors);
    }

    @Override
    public Optional<FloorEntity> findById(Long floorId) {
        return floorJpaRepo.findById(floorId);
    }

    @Override
    public Page<FloorEntity> findAllByBuildingId(Long buildingId, Pageable pageable) {
        return floorJpaRepo.findAllByBuilding_Id(buildingId, pageable);
    }

    @Override
    public Page<FloorEntity> findAll(Pageable pageable) {
        return floorJpaRepo.findAll(pageable);
    }

    @Override
    public boolean existsByFloorCode(String floorCode) {
        return floorJpaRepo.existsByFloorCode(floorCode);
    }

    @Override
    public void deleteById(Long floorId) {
        floorJpaRepo.deleteById(floorId);
    }

    @Override
    public FloorEntity findAllByFloorNameAndBuildingId(Long buildingId, String floorName) {
        return floorJpaRepo.findByBuilding_IdAndFloorName(buildingId, floorName);
    }
}