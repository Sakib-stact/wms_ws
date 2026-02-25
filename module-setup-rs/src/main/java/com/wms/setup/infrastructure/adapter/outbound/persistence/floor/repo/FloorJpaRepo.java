package com.wms.setup.infrastructure.adapter.outbound.persistence.floor.repo;

import com.wms.setup.infrastructure.adapter.outbound.persistence.floor.entity.FloorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FloorJpaRepo extends JpaRepository<FloorEntity,Long> {
    boolean existsByFloorCode(String floorCode);
}
