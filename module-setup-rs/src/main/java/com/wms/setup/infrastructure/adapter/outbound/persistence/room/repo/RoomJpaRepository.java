package com.wms.setup.infrastructure.adapter.outbound.persistence.room.repo;

import com.wms.setup.infrastructure.adapter.outbound.persistence.room.entity.RoomEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomJpaRepository extends JpaRepository<RoomEntity, Long> {

    boolean existsByRoomCode(String roomCode);
    Page<RoomEntity> findAllByFloor_FloorId(Long floorId, Pageable pageable);
    RoomEntity findByFloor_FloorIdAndRoomName(Long floorId, String roomName);
    long countByFloor_FloorId(Long floorId);
}
