package com.wms.warehouse.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.warehouse.application.port.in.RequisitionUseCase;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.requisition.RequisitionCreateRequest;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.requisition.RequisitionResponse;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.requisition.RequisitionUpdateRequest;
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

@Tag(name = "Requisition", description = "Requisition management APIs")
@RestController
@RequestMapping("/api/v1/requisition")
@RequiredArgsConstructor
@Slf4j
public class RequisitionController {

    private final RequisitionUseCase useCase;

    @Operation(
            summary = "Create Requisition",
            description = "Creates a new requisition"
    )
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RequisitionResponse>> create(
            @Valid @RequestBody RequisitionCreateRequest request) {

        try {
            log.info("Creating Requisition with reqNo: {}", request.getReqNo());

            return new ResponseEntity<>(
                    ResponseHandler.success("Requisition created successfully",
                            useCase.create(request)),
                    HttpStatus.CREATED
            );

        } catch (RuntimeException ex) {
            log.error("Requisition creation failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Requisition creation failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Update Requisition",
            description = "Partially updates an existing requisition by ID"
    )
    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RequisitionResponse>> update(
            @PathVariable Integer id,
            @Valid @RequestBody RequisitionUpdateRequest request) {

        try {
            log.info("Updating Requisition with ID: {}", id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Requisition updated successfully",
                            useCase.update(id, request))
            );

        } catch (RuntimeException ex) {
            log.error("Requisition update failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Requisition update failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Get Requisition by ID",
            description = "Fetches a requisition by its ID"
    )
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RequisitionResponse>> getById(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @PathVariable Integer id) {

        try {
            log.info("Fetching Requisition with ID: {} and timezone: {}", id, timezone);

            return ResponseEntity.ok(
                    ResponseHandler.success("Requisition fetched successfully",
                            useCase.getById(id))
            );

        } catch (RuntimeException ex) {
            log.error("Fetching Requisition failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Requisition not found", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @Operation(
            summary = "Get All Requisitions",
            description = "Returns paginated list of requisitions with optional search support"
    )
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Page<RequisitionResponse>>> getAll(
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
            log.info("Fetching Requisition list page: {}, size: {}, timezone: {}",
                    pageable.getPageNumber(),
                    pageable.getPageSize(),
                    timezone);

            return ResponseEntity.ok(
                    ResponseHandler.success("Requisitions fetched successfully",
                            useCase.getAll(pageable, searchTerm))
            );

        } catch (RuntimeException ex) {
            log.error("Fetching Requisition list failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Fetching Requisitions failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Delete Requisition",
            description = "Soft deletes a requisition by ID"
    )
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {

        try {
            log.info("Deleting Requisition with ID: {}", id);

            useCase.softDelete(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Requisition deleted successfully", null)
            );

        } catch (RuntimeException ex) {
            log.error("Requisition deletion failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Requisition deletion failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }
}