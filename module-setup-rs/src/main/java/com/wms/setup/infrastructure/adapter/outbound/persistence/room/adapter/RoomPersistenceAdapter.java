package com.wms.setup.infrastructure.adapter.outbound.persistence.room.adapter;

import com.wms.setup.application.port.out.RoomRepoPort;
import com.wms.setup.infrastructure.adapter.outbound.persistence.room.entity.RoomEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.room.repo.RoomJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class RoomPersistenceAdapter implements RoomRepoPort {

    private final RoomJpaRepository roomJpaRepo;

    @Override
    public RoomEntity findByRoomNameAndFloorId(Long floorId, String roomName) {
        return roomJpaRepo.findByFloor_FloorIdAndRoomName(floorId, roomName);
    }
    @Override
    public RoomEntity save(RoomEntity room) {
        return roomJpaRepo.save(room);
    }

    @Override
    public List<RoomEntity> saveAll(List<RoomEntity> rooms) {
        return roomJpaRepo.saveAll(rooms);
    }

    @Override
    public Optional<RoomEntity> findById(Long roomId) {
        return roomJpaRepo.findById(roomId);
    }

    @Override
    public Page<RoomEntity> findAll(Pageable pageable) {
        return roomJpaRepo.findAll(pageable);
    }

    @Override
    public Page<RoomEntity> findAllByFloorId(Long floorId, Pageable pageable) {
        return roomJpaRepo.findAllByFloor_FloorId(floorId, pageable);
    }

    @Override
    public boolean existsByRoomCode(String roomCode) {
        return roomJpaRepo.existsByRoomCode(roomCode);
    }

    @Override
    public void deleteById(Long roomId) {
        roomJpaRepo.deleteById(roomId);
    }

    @Override
    public long countByFloorId(Long floorId) {
        return roomJpaRepo.countByFloor_FloorId(floorId);
    }
}
