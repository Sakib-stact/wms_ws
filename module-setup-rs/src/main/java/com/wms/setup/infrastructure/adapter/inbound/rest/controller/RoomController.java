package com.wms.setup.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.setup.application.port.in.RoomUseCase;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.room.RoomCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.room.RoomResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.room.RoomUpdateRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Room Setup", description = "Room Setup management APIs")
@RestController
@RequestMapping("/api/v1/rooms")
@RequiredArgsConstructor
@Slf4j
public class RoomController {

    private final RoomUseCase roomUseCase;

    // ================= CREATE =================
    @Operation(summary = "Create new room", description = "Create a new room")
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RoomResponse>> create(@Valid @RequestBody RoomCreateRequest request) {

        try {
            log.info("Creating new company with name: {}", request.getRoomName());

            RoomResponse response = roomUseCase.create(request);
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

    // ================= UPDATE =================
    @Operation(summary = "Update Room", description = "Update existing Room")
    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RoomResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody RoomUpdateRequest request) {

        try {
            log.info("Partially updating Room with ID: {}", id);

            RoomResponse response = roomUseCase.update(id,request);
            return new ResponseEntity<>(
                    ResponseHandler.success("Room updated successfully", response),HttpStatus.OK
            );

        } catch (RuntimeException ex) {
            log.error("Room patch update failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Room update failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    // ================= GET BY ID =================
    @Operation(summary = "Get Room by ID", description = "Fetch Room details by ID")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<RoomResponse>> getById(@PathVariable Long id) {

        try {
            log.info("Fetching Room with ID: {}", id);

            RoomResponse response = roomUseCase.getById(id);
            return ResponseEntity.ok(
                    ResponseHandler.success("Room fetched successfully", response)
            );

        } catch (RuntimeException ex) {
            log.error("Fetching Room failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Room not found", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    // ================= GET ALL =================
    @Operation(summary = "Get all rooms", description = "Fetch all rooms with pagination")
    @GetMapping
    public ResponseEntity<ApiResponse<Page<RoomResponse>>> getAll(@ParameterObject @PageableDefault(size = 20) Pageable pageable) {

        log.info("Fetching all rooms");

        Page<RoomResponse> response = roomUseCase.getAll(pageable);
        return ResponseEntity.ok(
                ResponseHandler.success("rooms fetched successfully", response)
        );
    }

    // ================= SEARCH =================
    @Operation(summary = "Search rooms", description = "Search rooms by keyword")
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<Page<RoomResponse>>> search(
            @RequestParam String searchTerm,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {

        log.info("Searching rooms with keyword: {}", searchTerm);

        Page<RoomResponse> response = roomUseCase.search(searchTerm, pageable);
        return ResponseEntity.ok(
                ResponseHandler.success("Search completed successfully", response)
        );
    }

    // ================= SOFT DELETE =================
    @Operation(summary = "Soft delete room", description = "Soft delete room by ID")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {

        try {
            log.info("Soft deleting room with ID: {}", id);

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
