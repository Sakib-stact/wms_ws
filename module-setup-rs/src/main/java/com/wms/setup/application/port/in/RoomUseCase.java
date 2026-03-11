package com.wms.setup.application.port.in;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.room.RoomCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.room.RoomResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.room.RoomUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface RoomUseCase {

    List<RoomResponse> create(RoomCreateRequest request);

    RoomResponse update(Long roomId, RoomUpdateRequest request);

    RoomResponse getById(Long roomId);

    Page<RoomResponse> getAll(Pageable pageable);

    Page<RoomResponse> getAllByFloor(Long floorId, Pageable pageable);

    void softDelete(Long roomId);
}