package com.wms.setup.application.service;

import com.wms.commons.exception.NotFoundException;
import com.wms.setup.application.port.in.RoomUseCase;
import com.wms.setup.application.port.out.BuildingRepoPort;
import com.wms.setup.application.port.out.FloorRepoPort;
import com.wms.setup.application.port.out.RoomRepoPort;
import com.wms.setup.application.port.out.ZoneRepoPort;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.room.RoomCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.room.RoomItemRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.room.RoomResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.room.RoomUpdateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.mapper.RoomMapper;
import com.wms.setup.infrastructure.adapter.outbound.persistence.building.entity.BuildingEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.floor.entity.FloorEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.room.entity.RoomEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.zone.entity.ZoneEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

@Slf4j
@Service
@RequiredArgsConstructor
public class RoomService implements RoomUseCase {

    private final RoomRepoPort roomRepoPort;
    private final FloorRepoPort floorRepoPort;
    private final BuildingRepoPort buildingRepoPort;
    private final RoomMapper roomMapper;
    private final ZoneRepoPort zoneRepoPort;

//    @Override
//    @Transactional
//    public RoomResponse create(RoomCreateRequest request) {
//        log.info("Creating room for floor ID: {} and building ID: {}", request.floorId(), request.buildingId());
//
//        FloorEntity floor = floorRepoPort.findById(request.floorId())
//                .orElseThrow(() -> new NotFoundException(
//                        "Floor not found with ID: " + request.floorId()));
//
//        BuildingEntity building = buildingRepoPort.findById(request.buildingId())
//                .orElseThrow(() -> new NotFoundException(
//                        "Building not found with ID: " + request.buildingId()));
//
//        RoomEntity existingRoom = roomRepoPort.findByRoomNameAndFloorId(
//                request.floorId(),
//                request.roomName()
//        );
//
//        if(existingRoom == null) {
//            throw new NotFoundException(
//                    "Room '" + request.roomName() + "' not found under floor ID: " + request.floorId()
//            );
//        }
//
//        existingRoom.setFloor(floor);
//        existingRoom.setBuilding(building);
//
//        if (request.roomLength() != null) existingRoom.setRoomLength(request.roomLength());
//        if (request.roomWidth() != null)  existingRoom.setRoomWidth(request.roomWidth());
//        if (request.roomHeight() != null) existingRoom.setRoomHeight(request.roomHeight());
//        if (request.usableArea() != null) existingRoom.setUsableArea(request.usableArea());
//
//        RoomEntity saved = roomRepoPort.save(existingRoom);
//
//        // Auto-generate zone shells
//        if (request.numberOfZones() != null && request.numberOfZones() > 0) {
//
//            // Zone are implemented letter.
//            List<ZoneEntity> zones = IntStream.rangeClosed(1, request.numberOfZones())
//                    .mapToObj(i -> {
//                        ZoneEntity zone = new ZoneEntity();
//                        zone.setZoneCode(saved.getRoomCode() + "-Z" + i);
//                        zone.setZoneName("Zone-" + i);
//                        zone.setRoom(saved);
//                        return zone;
//                    })
//                    .toList();
//
//            zoneRepoPort.saveAll(zones);
//            log.info("Auto-generated {} zones for room ID: {}", zones.size(), saved.getRoomId());
//        }
//
//        log.info("Room created with ID: {} and code: {}", saved.getRoomId(), saved.getRoomCode());
//        return roomMapper.toResponse(saved);
//    }

    @Override
    @Transactional
    public List<RoomResponse> create(RoomCreateRequest request) {

        FloorEntity floor = floorRepoPort.findById(request.floorId())
                .orElseThrow(() ->
                        new NotFoundException("Floor not found with ID: " + request.floorId()));

        List<RoomEntity> roomList = new ArrayList<>();
        List<ZoneEntity> zoneList = new ArrayList<>();

        //  Prepare Rooms
        for (RoomItemRequest roomReq : request.rooms()) {

            RoomEntity existingRoom = roomRepoPort.findByRoomNameAndFloorId(
                    request.floorId(),
                    roomReq.roomName()
            );
            if (existingRoom == null) {
                throw new NotFoundException(
                        "Room '" + roomReq.roomName() +
                                "' not found under floor ID: " + request.floorId());
            }
            existingRoom.setFloor(floor);
            existingRoom.setNumberOfZones(roomReq.numberOfZones());
            roomList.add(existingRoom);
        }

        // Save all rooms
        List<RoomEntity> savedRooms = roomRepoPort.saveAll(roomList);


        // Generate Zones
        for (int r = 0; r < savedRooms.size(); r++) {

            RoomEntity savedRoom = savedRooms.get(r);
            RoomItemRequest roomReq = request.rooms().get(r);

            if (roomReq.numberOfZones() != null && roomReq.numberOfZones() > 0) {
                List<ZoneEntity> zones = IntStream.rangeClosed(1, roomReq.numberOfZones())
                        .mapToObj(i -> {
                            ZoneEntity zone = new ZoneEntity();

                            zone.setZoneCode(savedRoom.getRoomCode() + "-Z" + i);
                            zone.setZoneName("Zone-" + i);
                            zone.setRoom(savedRoom);

                            return zone;
                        }).toList();

                zoneList.addAll(zones);
            }
        }

        // Save all zones
        zoneRepoPort.saveAll(zoneList);

        log.info("Saved {} rooms and {} zones", savedRooms.size(), zoneList.size());

        return savedRooms.stream()
                .map(roomMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public RoomResponse update(Long roomId, RoomUpdateRequest request) {
        log.info("Updating room with ID: {}", roomId);

        RoomEntity existing = roomRepoPort.findById(roomId)
                .orElseThrow(() -> new IllegalArgumentException("Room not found with ID: " + roomId));

        if (request.roomName() != null) {
            existing.setRoomName(request.roomName());
        }

        roomMapper.updateEntity(request, existing);

        if (request.buildingId() != null) {
            BuildingEntity building = buildingRepoPort.findById(request.buildingId())
                    .orElseThrow(() -> new NotFoundException(
                            "Building not found with ID: " + request.buildingId()
                    ));

            existing.setBuilding(building);
        }

        RoomEntity updated = roomRepoPort.save(existing);

        log.info("Room updated successfully with ID: {}", roomId);
        return roomMapper.toResponse(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public RoomResponse getById(Long roomId) {
        return roomRepoPort.findById(roomId)
                .map(roomMapper::toResponse)
                .orElseThrow(() -> new IllegalArgumentException("Room not found with ID: " + roomId));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RoomResponse> getAll(Pageable pageable) {
        return roomRepoPort.findAll(pageable).map(roomMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RoomResponse> getAllByFloor(Long floorId, Pageable pageable) {
        return roomRepoPort.findAllByFloorId(floorId, pageable).map(roomMapper::toResponse);
    }

    @Override
    @Transactional
    public void softDelete(Long roomId) {
        roomRepoPort.findById(roomId)
                .orElseThrow(() -> new IllegalArgumentException("Room not found with ID: " + roomId));
        roomRepoPort.deleteById(roomId);
        log.info("Room deleted with ID: {}", roomId);
    }
}