package com.wms.warehouse.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.warehouse.application.port.in.NonComplianceUseCase;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.document.*;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.noncompliance.NonComplianceCreateRequest;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.noncompliance.NonComplianceResponse;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.noncompliance.NonComplianceUpdateRequest;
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
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@Tag(name = "NonCompliance", description = "Non-Compliance management APIs")
@RestController
@RequestMapping("/api/v1/non-compliances")
@RequiredArgsConstructor
@Slf4j
public class NonComplianceController {

    private final NonComplianceUseCase useCase;

    @Operation(
            summary = "Create Non Compliance",
            description = "Creates a new Non Compliance configuration"
    )
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<NonComplianceResponse>> create(
            @Valid @RequestBody NonComplianceCreateRequest request) {

        try {
            log.info("Creating NC with code: {}", request.getNcCode());

            NonComplianceResponse response = useCase.create(request);
            return new ResponseEntity<>(
                    ResponseHandler.success("NonCompliance created successfully", response),
                    HttpStatus.CREATED
            );
        } catch (RuntimeException ex) {
            log.error("NC creation failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("NonCompliance creation failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Partially Update Non Compliance",
            description = "Updates selected fields of existing Non Compliance"
    )
    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<NonComplianceResponse>> patch(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @PathVariable Long id,
            @Valid @RequestBody NonComplianceUpdateRequest request) {

        try {
            log.info("Patching NC with ID: {}", id);

            NonComplianceResponse response = useCase.update(id, request);

            return ResponseEntity.ok(
                    ResponseHandler.success("NonCompliance updated successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("NC patch failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("NonCompliance update failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Get Non Compliance by ID",
            description = "Fetch Non Compliance details by ID"
    )
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<NonComplianceResponse>> getById(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @PathVariable Long id) {

        try {
            log.info("Fetching NC with ID: {}", id);

            NonComplianceResponse response = useCase.getById(id);
            return ResponseEntity.ok(
                    ResponseHandler.success("NonCompliance fetched successfully", response)
            );
        } catch (RuntimeException ex) {

            log.error("Fetching NC failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("NonCompliance not found", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @Operation(
            summary = "Get all Non Compliance",
            description = "Fetch all Non Compliance details"
    )
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Page<NonComplianceResponse>>> getAll(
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
            log.info("Fetching NC with page: {}, size: {}, timezone: {}",
                    pageable.getPageNumber(),
                    pageable.getPageSize(),
                    timezone);

            Page<NonComplianceResponse> response =
                    useCase.getAll(pageable, searchTerm);

            return ResponseEntity.ok(
                    ResponseHandler.success("NonCompliances fetched successfully", response)
            );
        } catch (RuntimeException ex) {

            log.error("Fetching NC failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Fetching NonCompliances failed", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @Operation(
            summary = "Delete Non Compliance",
            description = "Soft delete Non Compliance by ID"
    )
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {

        try {
            log.info("Deleting NC with ID: {}", id);

            useCase.softDelete(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("NonCompliance deleted successfully", null)
            );
        } catch (RuntimeException ex) {

            log.error("NC deletion failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("NonCompliance deletion failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }
}
