package com.wms.setup.application.port.out;

import com.wms.setup.infrastructure.adapter.outbound.persistence.room.entity.RoomEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface RoomRepoPort {
    RoomEntity findByRoomNameAndFloorId(Long floorId, String roomName);
    RoomEntity save(RoomEntity room);
    List<RoomEntity> saveAll(List<RoomEntity> rooms);
    Optional<RoomEntity> findById(Long roomId);
    Page<RoomEntity> findAll(Pageable pageable);
    Page<RoomEntity> findAllByFloorId(Long floorId, Pageable pageable);
    boolean existsByRoomCode(String roomCode);
    void deleteById(Long roomId);
    long countByFloorId(Long floorId);
}