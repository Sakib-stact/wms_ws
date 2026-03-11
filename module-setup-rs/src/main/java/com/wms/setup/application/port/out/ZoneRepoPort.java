package com.wms.setup.application.port.out;

import com.wms.setup.infrastructure.adapter.outbound.persistence.room.entity.RoomEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.zone.entity.ZoneEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface ZoneRepoPort {

    ZoneEntity findByZoneNameAndRoomId(Long roomId, String zoneName);

    ZoneEntity save(ZoneEntity zone);

    List<ZoneEntity> saveAll(List<ZoneEntity> zones);

    Optional<ZoneEntity> findById(Long zoneId);

    Page<ZoneEntity> findAll(Pageable pageable);

    Page<ZoneEntity> findAllByRoomId(Long roomId, Pageable pageable);

    boolean existsByZoneCode(String zoneCode);

    void deleteById(Long zoneId);

}
