package com.wms.audit.infrastucture.adapter.outbound.persistance.repo;

import com.wms.audit.infrastucture.adapter.outbound.persistance.entity.ActivityLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface ActivityLogJpaRepository extends JpaRepository<ActivityLogEntity, Long> {

    @Query("SELECT a FROM ActivityLogEntity a ORDER BY a.blockNumber DESC LIMIT 1")
    Optional<ActivityLogEntity> findLatestBlock();
}