package com.wms.setup.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.setup.application.port.in.ZoneUseCase;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.Zone.ZoneCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.Zone.ZoneResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.Zone.ZoneUpdateRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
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

import java.util.List;

@Tag(name = "Zone", description = "Zone management APIs")
@RestController
@RequestMapping("/api/v1/zones")
@RequiredArgsConstructor
@Slf4j
public class ZoneController {

    private final ZoneUseCase zoneUseCase;

    @Operation(summary = "Create new zone", description = "Create a new zone under a room")
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<List<ZoneResponse>>> create(@Valid @RequestBody ZoneCreateRequest request) {
        try {
            log.info("Creating new zone for room ID: {}", request.getRoomId());

            List<ZoneResponse> response = zoneUseCase.create(request);
            return new ResponseEntity<>(
                    ResponseHandler.success("Zone created successfully", response),
                    HttpStatus.CREATED
            );
        } catch (RuntimeException ex) {
            log.error("Zone creation failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Zone creation failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(summary = "Update Zone", description = "Partially update an existing zone")
    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<ZoneResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody ZoneUpdateRequest request) {
        try {
            log.info("Updating zone with ID: {}", id);

            ZoneResponse response = zoneUseCase.update(id, request);
            return new ResponseEntity<>(
                    ResponseHandler.success("Zone updated successfully", response),
                    HttpStatus.OK
            );
        } catch (RuntimeException ex) {
            log.error("Zone update failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Zone update failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(summary = "Get zone by ID", description = "Retrieve a zone by its ID")
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<ZoneResponse>> getById(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @PathVariable Long id) {
        try {
            log.info("Fetching zone with ID: {}", id);

            ZoneResponse response = zoneUseCase.getById(id);
            return ResponseEntity.ok(
                    ResponseHandler.success("Zone fetched successfully", response)
            );
        } catch (RuntimeException ex) {
            log.error("Fetching zone failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Zone not found", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @Operation(summary = "Get all zones", description = "Retrieve all zones with pagination")
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Page<ZoneResponse>>> getAll(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {
        log.info("Fetching all zones - page: {}, size: {}", pageable.getPageNumber(), pageable.getPageSize());

        Page<ZoneResponse> response = zoneUseCase.getAll(pageable);
        return ResponseEntity.ok(
                ResponseHandler.success("Zones fetched successfully", response)
        );
    }

    @Operation(summary = "Get zones by roomId", description = "Retrieve all zones under a specific room")
    @GetMapping("/room/{roomId}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Page<ZoneResponse>>> getAllByRoomId(
            @PathVariable Long roomId,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {
        log.info("Fetching zones for room ID: {}", roomId);

        Page<ZoneResponse> response = zoneUseCase.getAllByRoomId(roomId, pageable);
        return ResponseEntity.ok(
                ResponseHandler.success("Zones fetched successfully", response)
        );
    }

    @Operation(summary = "Delete zone", description = "Delete a zone by its ID")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        try {
            log.info("Deleting zone with ID: {}", id);

            zoneUseCase.softDelete(id);
            return ResponseEntity.ok(
                    ResponseHandler.success("Zone deleted successfully", null)
            );
        } catch (RuntimeException ex) {
            log.error("Zone deletion failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Zone deletion failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

}
