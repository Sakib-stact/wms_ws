package com.wms.setup.infrastructure.adapter.outbound.persistence.zone.adapter;

import com.wms.setup.application.port.out.ZoneRepoPort;
import com.wms.setup.infrastructure.adapter.outbound.persistence.zone.entity.ZoneEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.zone.repo.ZoneJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ZonePersistenceAdapter implements ZoneRepoPort {

    private final ZoneJpaRepository zoneJpaRepo;

    @Override
    public ZoneEntity findByZoneNameAndRoomId(Long roomId, String zoneName) {
        return zoneJpaRepo.findByRoom_RoomIdAndZoneName(roomId,zoneName);
    }

    @Override
    public ZoneEntity save(ZoneEntity zone) {
        return zoneJpaRepo.save(zone);
    }

    @Override
    public List<ZoneEntity> saveAll(List<ZoneEntity> zones) {
        return zoneJpaRepo.saveAll(zones);
    }

    @Override
    public Optional<ZoneEntity> findById(Long zoneId) {
        return zoneJpaRepo.findById(zoneId);
    }

    @Override
    public Page<ZoneEntity> findAll(Pageable pageable) {
        return zoneJpaRepo.findAll(pageable);
    }

    @Override
    public Page<ZoneEntity> findAllByRoomId(Long roomId, Pageable pageable) {
        return zoneJpaRepo.findAllByRoom_RoomId(roomId, pageable);
    }

    @Override
    public boolean existsByZoneCode(String zoneCode) {
        return zoneJpaRepo.existsByZoneCode(zoneCode);
    }

    @Override
    public void deleteById(Long zoneId) {
        zoneJpaRepo.deleteById(zoneId);
    }

}
