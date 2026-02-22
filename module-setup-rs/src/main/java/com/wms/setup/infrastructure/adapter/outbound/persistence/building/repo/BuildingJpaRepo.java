package com.wms.setup.infrastructure.adapter.outbound.persistence.building.repo;

import com.wms.setup.infrastructure.adapter.outbound.persistence.building.entity.BuildingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BuildingJpaRepo extends JpaRepository<BuildingEntity,Long> {
    boolean existsByBuildingCode(String buildingCode);
}
