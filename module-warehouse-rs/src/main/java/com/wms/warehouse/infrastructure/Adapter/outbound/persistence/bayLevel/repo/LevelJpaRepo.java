package com.wms.warehouse.infrastructure.adapter.outbound.persistence.bayLevel.repo;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bayLevel.entitys.LevelEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LevelJpaRepo extends JpaRepository<LevelEntity,Long> {

}
