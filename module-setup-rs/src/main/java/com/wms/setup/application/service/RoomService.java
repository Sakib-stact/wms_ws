package com.wms.setup.application.service;

import com.wms.commons.exception.ValidationFailedException;
import com.wms.setup.application.port.in.RoomUseCase;
import com.wms.setup.application.port.out.RoomRepositoryPort;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.room.RoomCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.room.RoomResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.room.RoomUpdateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.mapper.RoomMapper;
import com.wms.setup.infrastructure.adapter.outbound.persistence.room.entity.RoomEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class RoomService implements RoomUseCase {

    private  final RoomRepositoryPort roomRepositoryPort;
    private final RoomMapper roomMapper;

    @Transactional
    @Override
    public RoomResponse create(RoomCreateRequest request) {
        log.info("Creating new Room: {}", request);

        if (roomRepositoryPort.existsByRoomName(request.getRoomName())){
            throw new ValidationFailedException("Room with name '" + request.getRoomName() + "' already exists");
        }
        if (roomRepositoryPort.existsByRoomCode(request.getRoomCode())){
            throw new ValidationFailedException("Room with code '" + request.getRoomCode() + "' already exists");
        }
        //  MapStruct handles mapping
        RoomEntity entity = roomMapper.toEntity(request);
        RoomEntity saved = roomRepositoryPort.save(entity);

        return roomMapper.toResponse(saved);

    }

    @Override
    public RoomResponse update(Long roomId, RoomUpdateRequest request) {
        log.info("Updating room with ID: {}", roomId);


        return null;
    }

    @Override
    public RoomResponse getById(Long roomId) {
        return null;
    }

    @Override
    public Page<RoomResponse> getAll(Pageable pageable) {
        return null;
    }

    @Override
    public Page<RoomResponse> search(String searchTerm, Pageable pageable) {
        return null;
    }

    @Override
    public void softDelete(Long roomId) {

    }
}
