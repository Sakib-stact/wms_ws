package com.wms.setup.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.setup.application.port.in.UomUseCase;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.uom.*;
import io.swagger.v3.oas.annotations.*;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.*;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@Tag(name = "UOM", description = "Unit of Measure management APIs")
@RestController
@RequestMapping("/api/v1/uoms")
@RequiredArgsConstructor
@Slf4j
public class UomController {

    private final UomUseCase useCase;

    @Operation(summary = "Create UOM", description = "Create new Unit of Measure")
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<UomResponse>> create(
            @Valid @RequestBody UomCreateRequest request) {

        try {
            log.info("Creating UOM with code: {}", request.getUomCode());

            return new ResponseEntity<>(
                    ResponseHandler.success("UOM created successfully",
                            useCase.create(request)),
                    HttpStatus.CREATED
            );

        } catch (RuntimeException ex) {
            log.error("UOM creation failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("UOM creation failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(summary = "Update UOM", description = "Partially update UOM")
    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<UomResponse>> update(
            @PathVariable Integer id,
            @Valid @RequestBody UomUpdateRequest request) {

        try {
            log.info("Updating UOM with ID: {}", id);

            return ResponseEntity.ok(
                    ResponseHandler.success("UOM updated successfully",
                            useCase.update(id, request))
            );

        } catch (RuntimeException ex) {
            log.error("UOM update failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("UOM update failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(summary = "Get UOM by ID", description = "Fetch UOM by ID")
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<UomResponse>> getById(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @PathVariable Integer id) {

        try {
            log.info("Fetching UOM with ID: {} and timezone: {}", id, timezone);

            return ResponseEntity.ok(
                    ResponseHandler.success("UOM fetched successfully",
                            useCase.getById(id))
            );

        } catch (RuntimeException ex) {
            log.error("Fetching UOM failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("UOM not found", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @Operation(summary = "Get All UOMs", description = "Fetch paginated UOM list")
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Page<UomResponse>>> getAll(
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
            log.info("Fetching UOM list page: {}, size: {}, timezone: {}",
                    pageable.getPageNumber(),
                    pageable.getPageSize(),
                    timezone);

            return ResponseEntity.ok(
                    ResponseHandler.success("UOMs fetched successfully",
                            useCase.getAll(pageable, searchTerm))
            );

        } catch (RuntimeException ex) {
            log.error("Fetching UOM list failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Fetching UOM failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(summary = "Delete UOM", description = "Soft delete UOM by ID")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {

        try {
            log.info("Deleting UOM with ID: {}", id);

            useCase.softDelete(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("UOM deleted successfully", null)
            );

        } catch (RuntimeException ex) {
            log.error("UOM deletion failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("UOM deletion failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }
}