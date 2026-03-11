package com.wms.setup.application.port.out;

import com.wms.setup.infrastructure.adapter.outbound.persistence.floor.entity.FloorEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface FloorRepoPort {
    FloorEntity save(FloorEntity floor);
    List<FloorEntity> saveAll(List<FloorEntity> floors);
    Optional<FloorEntity> findById(Long floorId);
    Page<FloorEntity> findAllByBuildingId(Long buildingId, Pageable pageable);
    Page<FloorEntity> findAll(Pageable pageable);
    boolean existsByFloorCode(String floorCode);
    void deleteById(Long floorId);
    FloorEntity findAllByFloorNameAndBuildingId(Long buildingId, String floorName);
}