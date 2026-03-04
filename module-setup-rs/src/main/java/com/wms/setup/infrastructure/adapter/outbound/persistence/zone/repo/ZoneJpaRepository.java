package com.wms.setup.infrastructure.adapter.outbound.persistence.zone.repo;

import com.wms.setup.infrastructure.adapter.outbound.persistence.zone.entity.ZoneEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ZoneJpaRepository extends JpaRepository<ZoneEntity,Long> {

    ZoneEntity findByZoneCode(String zoneCode);

    boolean existsByZoneCode(String zoneCode);

    Page<ZoneEntity> findAllByRoom_RoomId(Long roomId, Pageable pageable);

    ZoneEntity findByRoom_RoomIdAndZoneName(Long roomId, String zoneName);


}
