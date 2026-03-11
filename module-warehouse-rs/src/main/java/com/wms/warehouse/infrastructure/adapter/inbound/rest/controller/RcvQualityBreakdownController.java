package com.wms.warehouse.infrastructure.adapter.inbound.rest.controller;

import com.wms.warehouse.application.port.in.RcvQualityBreakdownUseCase;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvqualitybreakdown.*;
import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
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

@Tag(name = "RcvQualityBreakdown", description = "Receiving Quality Breakdown APIs")
@RestController
@RequestMapping("/api/v1/rcv-quality-breakdowns")
@RequiredArgsConstructor
@Slf4j
public class RcvQualityBreakdownController {

    private final RcvQualityBreakdownUseCase useCase;

    @Operation(
            summary = "Create Quality Breakdown",
            description = "Creates a new receiving quality breakdown record"
    )
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RcvQualityBreakdownResponse>> create(
            @Valid @RequestBody RcvQualityBreakdownCreateRequest request) {

        try {

            log.info("Creating Quality Breakdown for quality verification: {}", request.getQualityVId());

            RcvQualityBreakdownResponse response = useCase.create(request);

            return new ResponseEntity<>(
                    ResponseHandler.success("Breakdown created successfully", response),
                    HttpStatus.CREATED
            );

        } catch (RuntimeException ex) {

            log.error("Quality breakdown creation failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Breakdown creation failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Update Quality Breakdown",
            description = "Partially update existing quality breakdown"
    )
    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RcvQualityBreakdownResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody RcvQualityBreakdownUpdateRequest request) {

        try {

            log.info("Updating Quality Breakdown with ID: {}", id);

            RcvQualityBreakdownResponse response = useCase.update(id, request);

            return ResponseEntity.ok(
                    ResponseHandler.success("Breakdown updated successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Quality breakdown update failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Breakdown update failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Get Quality Breakdown by ID",
            description = "Fetch quality breakdown details by ID"
    )
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RcvQualityBreakdownResponse>> getById(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @PathVariable Long id) {

        try {

            log.info("Fetching Quality Breakdown ID: {} with timezone: {}", id, timezone);

            RcvQualityBreakdownResponse response = useCase.getById(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Breakdown fetched successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Fetching Quality Breakdown failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Breakdown not found", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @Operation(
            summary = "Get All Quality Breakdown",
            description = "Fetch paginated list of quality breakdowns with optional search"
    )
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Page<RcvQualityBreakdownResponse>>> getAll(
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

            log.info("Fetching Quality Breakdowns with page: {}, size: {}, timezone: {}",
                    pageable.getPageNumber(),
                    pageable.getPageSize(),
                    timezone);

            Page<RcvQualityBreakdownResponse> response =
                    useCase.getAll(pageable, searchTerm);

            return ResponseEntity.ok(
                    ResponseHandler.success("Breakdowns fetched successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Fetching Quality Breakdowns failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Fetching failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Delete Quality Breakdown",
            description = "Soft delete quality breakdown by ID"
    )
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {

        try {

            log.info("Deleting Quality Breakdown ID: {}", id);

            useCase.softDelete(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Breakdown deleted successfully", null)
            );

        } catch (RuntimeException ex) {

            log.error("Quality breakdown deletion failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Deletion failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }
}