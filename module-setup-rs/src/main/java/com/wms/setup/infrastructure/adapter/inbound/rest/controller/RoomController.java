package com.wms.setup.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.setup.application.port.in.RoomUseCase;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.room.RoomCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.room.RoomResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.room.RoomUpdateRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Room", description = "Room management APIs")
@RestController
@RequestMapping("/api/v1/rooms")
@Slf4j
public class RoomController {

    private final RoomUseCase roomUseCase;

    public RoomController(RoomUseCase roomUseCase) {
        this.roomUseCase = roomUseCase;
    }

    @Operation(summary = "Create new room", description = "Create a new room under a floor")
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<List<RoomResponse>>> create(@Valid @RequestBody RoomCreateRequest request) {
        try {
            log.info("Creating new room for floor ID: {}", request.floorId());

            List<RoomResponse> response = roomUseCase.create(request);
            return new ResponseEntity<>(
                    ResponseHandler.success("Room created successfully", response),
                    HttpStatus.CREATED
            );
        } catch (RuntimeException ex) {
            log.error("Room creation failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Room creation failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(summary = "Update room", description = "Partially update an existing room")
    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RoomResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody RoomUpdateRequest request) {
        try {
            log.info("Updating room with ID: {}", id);

            RoomResponse response = roomUseCase.update(id, request);
            return new ResponseEntity<>(
                    ResponseHandler.success("Room updated successfully", response),
                    HttpStatus.OK
            );
        } catch (RuntimeException ex) {
            log.error("Room update failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Room update failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(summary = "Get room by ID", description = "Retrieve a room by its ID")
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RoomResponse>> getById(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @PathVariable Long id) {
        try {
            log.info("Fetching room with ID: {}", id);

            RoomResponse response = roomUseCase.getById(id);
            return ResponseEntity.ok(
                    ResponseHandler.success("Room fetched successfully", response)
            );
        } catch (RuntimeException ex) {
            log.error("Fetching room failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Room not found", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @Operation(summary = "Get all rooms", description = "Retrieve all rooms with pagination")
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Page<RoomResponse>>> getAll(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {
        log.info("Fetching all rooms - page: {}, size: {}", pageable.getPageNumber(), pageable.getPageSize());

        Page<RoomResponse> response = roomUseCase.getAll(pageable);
        return ResponseEntity.ok(
                ResponseHandler.success("Rooms fetched successfully", response)
        );
    }

    @Operation(summary = "Get rooms by floor", description = "Retrieve all rooms under a specific floor")
    @GetMapping("/floor/{floorId}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Page<RoomResponse>>> getAllByFloor(
            @PathVariable Long floorId,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {
        log.info("Fetching rooms for floor ID: {}", floorId);

        Page<RoomResponse> response = roomUseCase.getAllByFloor(floorId, pageable);
        return ResponseEntity.ok(
                ResponseHandler.success("Rooms fetched successfully", response)
        );
    }

    @Operation(summary = "Delete room", description = "Delete a room by its ID")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        try {
            log.info("Deleting room with ID: {}", id);

            roomUseCase.softDelete(id);
            return ResponseEntity.ok(
                    ResponseHandler.success("Room deleted successfully", null)
            );
        } catch (RuntimeException ex) {
            log.error("Room deletion failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Room deletion failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }
}