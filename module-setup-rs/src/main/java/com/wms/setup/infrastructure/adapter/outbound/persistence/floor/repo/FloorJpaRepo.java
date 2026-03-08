package com.wms.setup.infrastructure.adapter.outbound.persistence.floor.repo;

import com.wms.setup.infrastructure.adapter.outbound.persistence.floor.entity.FloorEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface FloorJpaRepo extends JpaRepository<FloorEntity, Long> {
    boolean existsByFloorCode(String floorCode);
    Page<FloorEntity> findAllByBuilding_Id(Long buildingId, Pageable pageable);

    @EntityGraph(attributePaths = {"building"})
    Page<FloorEntity> findAll(Pageable pageable);

    FloorEntity findByBuilding_IdAndFloorName(Long buildingId, String floorName);
}