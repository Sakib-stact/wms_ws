package com.wms.setup.infrastructure.adapter.outbound.persistence.room.adapter;

import com.wms.setup.application.port.out.RoomRepositoryPort;
import com.wms.setup.infrastructure.adapter.outbound.persistence.room.entity.RoomEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.room.repo.RoomJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class RoomRepositoryAdapter implements RoomRepositoryPort {

    private final RoomJpaRepository repo;

    @Override
    public RoomEntity save(RoomEntity entity) {
        return repo.save(entity);
    }

    @Override
    public Optional<RoomEntity> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    public Page<RoomEntity> findAll(Pageable pageable) {
        return repo.findAll(pageable);
    }

    @Override
    public Page<RoomEntity> search(String searchTerm, Pageable pageable) {
        return repo.search(searchTerm == null ? "" : searchTerm, pageable);
    }

    @Override
    public void delete(RoomEntity entity) {
        repo.delete(entity);
    }

    @Override
    public boolean existsByRoomCode(String code) {
        return repo.existsByRoomCode(code);
    }

    @Override
    public boolean existsByRoomName(String name) {
        return repo.existsByRoomName(name);
    }


}
