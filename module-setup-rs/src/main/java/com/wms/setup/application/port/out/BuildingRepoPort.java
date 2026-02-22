package com.wms.setup.application.port.out;

import com.wms.setup.infrastructure.adapter.outbound.persistence.building.entity.BuildingEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

public interface BuildingRepoPort {
    boolean existsByBuildingCode(String buildingCode);
    BuildingEntity save(BuildingEntity building);
    Page<BuildingEntity> getAll(Pageable pageable);
    Optional<BuildingEntity> findById(Long id);
    void deleteById(Long id);

}
