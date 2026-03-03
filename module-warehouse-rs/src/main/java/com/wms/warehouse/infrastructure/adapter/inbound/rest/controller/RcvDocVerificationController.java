package com.wms.warehouse.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.warehouse.application.port.in.RcvDocVerificationUseCase;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvdocverification.RcvDocVerificationCreateRequest;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvdocverification.RcvDocVerificationResponse;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvdocverification.RcvDocVerificationUpdateRequest;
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

@Tag(name = "RcvDocVerification", description = "Receiving Document Verification management APIs")
@RestController
@RequestMapping("/api/v1/rcv-doc-verifications")
@RequiredArgsConstructor
@Slf4j
public class RcvDocVerificationController {

    private final RcvDocVerificationUseCase useCase;

    @Operation(
            summary = "Create Document Verification",
            description = "Creates a new receiving document verification record"
    )
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RcvDocVerificationResponse>> create(
            @Valid @RequestBody RcvDocVerificationCreateRequest request) {

        try {

            log.info("Creating Doc Verification for process: {}", request.getProcessId());

            RcvDocVerificationResponse response = useCase.create(request);

            return new ResponseEntity<>(
                    ResponseHandler.success("Doc verification created successfully", response),
                    HttpStatus.CREATED
            );

        } catch (RuntimeException ex) {

            log.error("Doc verification creation failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Doc verification creation failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Update Document Verification",
            description = "Partially update existing document verification"
    )
    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RcvDocVerificationResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody RcvDocVerificationUpdateRequest request) {

        try {

            log.info("Updating Doc Verification with ID: {}", id);

            RcvDocVerificationResponse response = useCase.update(id, request);

            return ResponseEntity.ok(
                    ResponseHandler.success("Doc verification updated successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Doc verification update failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Doc verification update failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Get Document Verification by ID",
            description = "Fetch document verification details by ID"
    )
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RcvDocVerificationResponse>> getById(

            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,

            @PathVariable Long id) {

        try {

            log.info("Fetching Doc Verification ID: {} with timezone: {}", id, timezone);

            RcvDocVerificationResponse response = useCase.getById(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Doc verification fetched successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Fetching Doc Verification failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Doc verification not found", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @Operation(
            summary = "Get All Document Verifications",
            description = "Fetch paginated list of document verifications with optional search"
    )
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Page<RcvDocVerificationResponse>>> getAll(

            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,

            @ParameterObject
            @PageableDefault(size = 20) Pageable pageable,

            @RequestParam(required = false) String searchTerm) {

        try {

            log.info("Fetching Doc Verifications with page: {}, size: {}, timezone: {}",
                    pageable.getPageNumber(),
                    pageable.getPageSize(),
                    timezone);

            Page<RcvDocVerificationResponse> response =
                    useCase.getAll(pageable);

            return ResponseEntity.ok(
                    ResponseHandler.success("Doc verifications fetched successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Fetching Doc Verifications failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Fetching doc verifications failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Delete Document Verification",
            description = "Soft delete document verification by ID"
    )
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {

        try {

            log.info("Deleting Doc Verification ID: {}", id);

            useCase.softDelete(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Doc verification deleted successfully", null)
            );

        } catch (RuntimeException ex) {

            log.error("Doc verification deletion failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Doc verification deletion failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }
}