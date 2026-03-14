package com.wms.setup.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.setup.application.port.in.RawMaterialUseCase;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.rawmaterial.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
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

import jakarta.validation.Valid;

@Tag(name = "Raw Materials", description = "Raw Material management APIs")
@RestController
@RequestMapping("/api/v1/raw-materials")
@RequiredArgsConstructor
@Slf4j
public class RawMaterialController {

    private final RawMaterialUseCase useCase;

    @Operation(summary = "Create Raw Material", description = "Create new Raw Material")
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RawMaterialResponse>> create(
            @Valid @RequestBody RawMaterialCreateRequest request) {

        try {
            log.info("Creating Raw Material with code: {}", request.getMaterialCode());

            return new ResponseEntity<>(
                    ResponseHandler.success("Raw Material created successfully",
                            useCase.create(request)),
                    HttpStatus.CREATED
            );

        } catch (RuntimeException ex) {
            log.error("Raw Material creation failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Raw Material creation failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(summary = "Update Raw Material", description = "Partially update Raw Material")
    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RawMaterialResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody RawMaterialUpdateRequest request) {

        try {
            log.info("Updating Raw Material with ID: {}", id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Raw Material updated successfully",
                            useCase.update(id, request))
            );

        } catch (RuntimeException ex) {
            log.error("Raw Material update failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Raw Material update failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(summary = "Get Raw Material by ID", description = "Fetch Raw Material by ID")
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RawMaterialResponse>> getById(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @PathVariable Long id) {

        try {
            log.info("Fetching Raw Material with ID: {} and timezone: {}", id, timezone);

            return ResponseEntity.ok(
                    ResponseHandler.success("Raw Material fetched successfully",
                            useCase.getById(id,timezone))
            );

        } catch (RuntimeException ex) {
            log.error("Fetching Raw Material failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Raw Material not found", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @Operation(summary = "Get All Raw Materials", description = "Fetch paginated Raw Material list")
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Page<RawMaterialResponse>>> getAll(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable,
            @RequestParam(required = false) String searchTerm) {

        try {
            log.info("Fetching Raw Material list page: {}, size: {}, timezone: {}",
                    pageable.getPageNumber(),
                    pageable.getPageSize(),
                    timezone);

            return ResponseEntity.ok(
                    ResponseHandler.success("Raw Materials fetched successfully",
                            useCase.getAll(pageable, searchTerm,timezone))
            );

        } catch (RuntimeException ex) {
            log.error("Fetching Raw Material list failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Fetching Raw Materials failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(summary = "Delete Raw Material", description = "Soft delete Raw Material by ID")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {

        try {
            log.info("Deleting Raw Material with ID: {}", id);

            useCase.softDelete(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Raw Material deleted successfully", null)
            );

        } catch (RuntimeException ex) {
            log.error("Raw Material deletion failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Raw Material deletion failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }
}