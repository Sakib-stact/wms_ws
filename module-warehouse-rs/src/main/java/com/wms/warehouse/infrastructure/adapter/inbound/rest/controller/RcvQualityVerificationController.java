package com.wms.warehouse.infrastructure.adapter.inbound.rest.controller;

import com.wms.warehouse.application.port.in.RcvQualityVerificationUseCase;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvqualityverification.*;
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

@Tag(name = "RcvQualityVerification", description = "Receiving Quality Verification APIs")
@RestController
@RequestMapping("/api/v1/rcv-quality-verifications")
@RequiredArgsConstructor
@Slf4j
public class RcvQualityVerificationController {

    private final RcvQualityVerificationUseCase useCase;

    @Operation(
            summary = "Create Quality Verification",
            description = "Creates a new receiving quality verification record"
    )
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RcvQualityVerificationResponse>> create(
            @Valid @RequestBody RcvQualityVerificationCreateRequest request) {

        try {

            log.info("Creating Quality Verification for process: {}", request.getProcessId());

            RcvQualityVerificationResponse response = useCase.create(request);

            return new ResponseEntity<>(
                    ResponseHandler.success("Quality verification created successfully", response),
                    HttpStatus.CREATED
            );

        } catch (RuntimeException ex) {

            log.error("Quality verification creation failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Quality verification creation failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Update Quality Verification",
            description = "Partially update existing quality verification"
    )
    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RcvQualityVerificationResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody RcvQualityVerificationUpdateRequest request) {

        try {

            log.info("Updating Quality Verification with ID: {}", id);

            RcvQualityVerificationResponse response = useCase.update(id, request);

            return ResponseEntity.ok(
                    ResponseHandler.success("Quality verification updated successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Quality verification update failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Quality verification update failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Get Quality Verification by ID",
            description = "Fetch quality verification details by ID"
    )
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RcvQualityVerificationResponse>> getById(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @PathVariable Long id) {

        try {

            log.info("Fetching Quality Verification ID: {} with timezone: {}", id, timezone);

            RcvQualityVerificationResponse response = useCase.getById(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Quality verification fetched successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Fetching Quality Verification failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Quality verification not found", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @Operation(
            summary = "Get All Quality Verifications",
            description = "Fetch paginated list of quality verifications with optional search"
    )
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Page<RcvQualityVerificationResponse>>> getAll(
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

            log.info("Fetching Quality Verifications with page: {}, size: {}, timezone: {}",
                    pageable.getPageNumber(),
                    pageable.getPageSize(),
                    timezone);

            Page<RcvQualityVerificationResponse> response =
                    useCase.getAll(pageable, searchTerm);

            return ResponseEntity.ok(
                    ResponseHandler.success("Quality verifications fetched successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Fetching Quality Verifications failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Fetching failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Delete Quality Verification",
            description = "Soft delete quality verification by ID"
    )
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {

        try {

            log.info("Deleting Quality Verification ID: {}", id);

            useCase.softDelete(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Quality verification deleted successfully", null)
            );

        } catch (RuntimeException ex) {

            log.error("Quality verification deletion failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Deletion failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }
}