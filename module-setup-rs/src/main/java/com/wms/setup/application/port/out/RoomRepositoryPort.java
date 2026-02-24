package com.wms.setup.application.port.out;

import com.wms.setup.infrastructure.adapter.outbound.persistence.room.entity.RoomEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface RoomRepositoryPort {

    RoomEntity save(RoomEntity entity);

    Optional<RoomEntity> findById(Long id);

    Page<RoomEntity> findAll(Pageable pageable);

    Page<RoomEntity> search(String searchTerm, Pageable pageable);

    void delete(RoomEntity entity);

    boolean existsByRoomCode(String code);

    boolean existsByRoomName(String name);

}
