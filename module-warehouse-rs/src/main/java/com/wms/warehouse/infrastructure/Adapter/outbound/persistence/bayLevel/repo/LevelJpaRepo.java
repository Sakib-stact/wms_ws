package com.wms.warehouse.infrastructure.adapter.outbound.persistence.bayLevel.repo;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bay.entitys.BayEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bayLevel.entitys.LevelEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LevelJpaRepo extends JpaRepository<LevelEntity,Long> {
    List<LevelEntity> findByBayId(Long bayId);

//    void deleteByBay(BayEntity bay_id);
}
