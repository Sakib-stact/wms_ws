package com.wms.setup.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.setup.application.port.in.FloorUseCase;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor.FloorCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor.FloorResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor.FloorUpdateRequest;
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

@Tag(name = "Floor", description = "Floor management APIs")
@RestController
@RequestMapping("/api/v1/floors")
@Slf4j
public class FloorController {

    private final FloorUseCase floorUseCase;

    public FloorController(FloorUseCase floorUseCase) {
        this.floorUseCase = floorUseCase;
    }

    @Operation(summary = "Create new floor", description = "Create a new floor under a building")
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<List<FloorResponse>>> create(@Valid @RequestBody FloorCreateRequest request) {
        try {
            log.info("Creating new floor for building ID: {}", request.buildingId());

            List<FloorResponse> response = floorUseCase.create(request);
            return new ResponseEntity<>(
                    ResponseHandler.success("Floor created successfully", response),
                    HttpStatus.CREATED
            );
        } catch (RuntimeException ex) {
            log.error("Floor creation failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Floor creation failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(summary = "Update floor", description = "Partially update an existing floor")
    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<FloorResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody FloorUpdateRequest request) {
        try {
            log.info("Updating floor with ID: {}", id);

            FloorResponse response = floorUseCase.update(id, request);
            return new ResponseEntity<>(
                    ResponseHandler.success("Floor updated successfully", response),
                    HttpStatus.OK
            );
        } catch (RuntimeException ex) {
            log.error("Floor update failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Floor update failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(summary = "Get floor by ID", description = "Retrieve a floor by its ID")
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<FloorResponse>> getById(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @PathVariable Long id) {
        try {
            log.info("Fetching floor with ID: {}", id);

            FloorResponse response = floorUseCase.getById(id);
            return ResponseEntity.ok(
                    ResponseHandler.success("Floor fetched successfully", response)
            );
        } catch (RuntimeException ex) {
            log.error("Fetching floor failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Floor not found", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @Operation(summary = "Get all floors", description = "Retrieve all floors with pagination")
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Page<FloorResponse>>> getAll(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {
        log.info("Fetching all floors with page: {}, size: {}", pageable.getPageNumber(), pageable.getPageSize());

        Page<FloorResponse> response = floorUseCase.getAll(pageable);
        return ResponseEntity.ok(
                ResponseHandler.success("Floors fetched successfully", response)
        );
    }

    @Operation(summary = "Get floors by building", description = "Retrieve all floors under a specific building")
    @GetMapping("/building/{buildingId}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Page<FloorResponse>>> getAllByBuilding(
            @PathVariable Long buildingId,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {
        log.info("Fetching floors for building ID: {}", buildingId);

        Page<FloorResponse> response = floorUseCase.getAllByBuilding(buildingId, pageable);
        return ResponseEntity.ok(
                ResponseHandler.success("Floors fetched successfully", response)
        );
    }

    @Operation(summary = "Delete floor", description = "Delete a floor by its ID")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        try {
            log.info("Deleting floor with ID: {}", id);

            floorUseCase.softDelete(id);
            return ResponseEntity.ok(
                    ResponseHandler.success("Floor deleted successfully", null)
            );
        } catch (RuntimeException ex) {
            log.error("Floor deletion failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Floor deletion failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }
}