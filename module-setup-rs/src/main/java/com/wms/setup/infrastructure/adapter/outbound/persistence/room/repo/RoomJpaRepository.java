package com.wms.setup.infrastructure.adapter.outbound.persistence.room.repo;

import com.wms.setup.infrastructure.adapter.outbound.persistence.room.entity.RoomEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface RoomJpaRepository extends JpaRepository<RoomEntity, Long> {

    boolean existsByRoomName(String roomName);

    boolean existsByRoomCode(String roomCode);

    @Query(value = "SELECT r FROM RoomEntity r WHERE LOWER(r.roomName) LIKE LOWER(CONCAT('%', :searchTerm, '%'))" +
            "or LOWER(r.roomCode) LIKE LOWER(CONCAT('%',:searchTerm,'%') )")
    Page<RoomEntity> search(String searchTerm, Pageable pageable);


}
