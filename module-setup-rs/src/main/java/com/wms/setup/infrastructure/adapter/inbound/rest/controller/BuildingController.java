package com.wms.setup.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.setup.application.port.in.BuildingUseCase;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.building.BuildingCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.building.BuildingResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.building.BuildingUpdateRequest;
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

@Tag(name = "Building", description = "Building management APIs")
@RestController
@RequestMapping("/api/v1/buildings")
@Slf4j
public class BuildingController {

    private final BuildingUseCase buildingUseCase;

    public BuildingController(BuildingUseCase buildingUseCase) {
        this.buildingUseCase = buildingUseCase;
    }

    @Operation(summary = "Create new building", description = "Create a new building")
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<BuildingResponse>> create(@Valid @RequestBody BuildingCreateRequest request) {
        try {
            log.info("Creating new building with code: {}", request.buildingCode());

            BuildingResponse response = buildingUseCase.create(request);
            return new ResponseEntity<>(
                    ResponseHandler.success("Building created successfully", response),
                    HttpStatus.CREATED
            );
        } catch (RuntimeException ex) {
            log.error("Building creation failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Building creation failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(summary = "Update building", description = "Partially update an existing building")
    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<BuildingResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody BuildingUpdateRequest request) {
        try {
            log.info("Updating building with ID: {}", id);

            BuildingResponse response = buildingUseCase.update(id, request);
            return new ResponseEntity<>(
                    ResponseHandler.success("Building updated successfully", response),
                    HttpStatus.OK
            );
        } catch (RuntimeException ex) {
            log.error("Building update failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Building update failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(summary = "Get building by ID", description = "Retrieve a building by its ID")
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<BuildingResponse>> getById(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @PathVariable Long id) {
        try {
            log.info("Fetching building with ID: {}", id);

            BuildingResponse response = buildingUseCase.getById(id);
            return ResponseEntity.ok(
                    ResponseHandler.success("Building fetched successfully", response)
            );
        } catch (RuntimeException ex) {
            log.error("Fetching building failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Building not found", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @Operation(summary = "Get all buildings", description = "Retrieve a list of all buildings with pagination")
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Page<BuildingResponse>>> getAll(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {
        log.info("Fetching all buildings with page: {}, size: {}", pageable.getPageNumber(), pageable.getPageSize());

        Page<BuildingResponse> response = buildingUseCase.getAll(pageable);
        return ResponseEntity.ok(
                ResponseHandler.success("Buildings fetched successfully", response)
        );
    }

    @Operation(summary = "Delete building", description = "Delete a building by its ID")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        try {
            log.info("Deleting building with ID: {}", id);

            buildingUseCase.softDelete(id);
            return ResponseEntity.ok(
                    ResponseHandler.success("Building deleted successfully", null)
            );
        } catch (RuntimeException ex) {
            log.error("Building deletion failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Building deletion failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }
}