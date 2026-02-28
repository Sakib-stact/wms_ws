package com.wms.setup.application.service;

import com.wms.commons.exception.ActionFailedException;
import com.wms.commons.exception.NotFoundException;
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
        RoomEntity entity = roomRepositoryPort.findById(roomId)
                .orElseThrow(() -> new NotFoundException("Room not found with roomId :"+roomId));

        if (roomRepositoryPort.existsByRoomName(request.getRoomName())){
            throw new ValidationFailedException("Room with name '" + request.getRoomName() + "' already exists");
        }
        if (roomRepositoryPort.existsByRoomCode(request.getRoomCode())){
            throw new ValidationFailedException("Room with code '" + request.getRoomCode() + "' already exists");
        }
        // Update existing entity
        roomMapper.updateEntity(request, entity);
        RoomEntity updated = roomRepositoryPort.save(entity);

        return roomMapper.toResponse(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public RoomResponse getById(Long roomId) {
        log.info("Fetching room with ID: {}", roomId);
        RoomEntity entity = roomRepositoryPort.findById(roomId)
                .orElseThrow(() -> new NotFoundException("Room not found with roomId :"+roomId));

        return roomMapper.toResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RoomResponse> getAll(Pageable pageable) {
        return roomRepositoryPort.findAll(pageable).map(roomMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RoomResponse> search(String searchTerm, Pageable pageable) {
        return roomRepositoryPort.search(searchTerm, pageable).map(roomMapper::toResponse);
    }

    @Override
    public void softDelete(Long roomId) {
        log.info("Deleting room with ID: {}", roomId);

        RoomEntity entity = roomRepositoryPort.findById(roomId).orElseThrow(() -> new NotFoundException("Room not found with roomId :"+roomId));

        try {
            roomRepositoryPort.delete(entity);
        }catch (Exception ex){
            log.error("Room delete failed: ", ex);
            throw new ActionFailedException("Room delete failed");
        }
    }

}
