package com.wms.warehouse.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.warehouse.application.port.in.RequisitionStatusUseCase;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.requisitionstatus.RequisitionStatusCreateRequest;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.requisitionstatus.RequisitionStatusResponse;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.requisitionstatus.RequisitionStatusUpdateRequest;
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

@Tag(name = "Requisition Status", description = "Requisition Status management APIs")
@RestController
@RequestMapping("/api/v1/requisition-status")
@RequiredArgsConstructor
@Slf4j
public class RequisitionStatusController {

    private final RequisitionStatusUseCase useCase;

    @Operation(
            summary = "Create Requisition",
            description = "Creates a new requisition"
    )
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RequisitionStatusResponse>> create(
            @Valid @RequestBody RequisitionStatusCreateRequest request) {

        try {
            log.info("Creating Requisition Status | reqId: {} | status: {}",
                    request.getReqId(),
                    request.getStatus());

            return new ResponseEntity<>(
                    ResponseHandler.success("Requisition Status created successfully",
                            useCase.create(request)),
                    HttpStatus.CREATED
            );

        } catch (RuntimeException ex) {
            log.error("Requisition Status creation failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Requisition Status creation failed", 409, ex),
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
    public ResponseEntity<ApiResponse<RequisitionStatusResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody RequisitionStatusUpdateRequest request) {

        try {
            log.info("Updating Requisition Status with ID: {}", id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Requisition Status updated successfully",
                            useCase.update(id, request))
            );

        } catch (RuntimeException ex) {
            log.error("Requisition Status update failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Requisition Status update failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Get Requisition by ID",
            description = "Fetches a requisition by ID"
    )
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RequisitionStatusResponse>> getById(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @PathVariable Long id) {

        try {
            log.info("Fetching Requisition Status with ID: {} and timezone: {}", id, timezone);

            return ResponseEntity.ok(
                    ResponseHandler.success("Requisition Status fetched successfully",
                            useCase.getById(id))
            );

        } catch (RuntimeException ex) {
            log.error("Fetching Requisition Status failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Requisition Status not found", 404, ex),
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
    public ResponseEntity<ApiResponse<Page<RequisitionStatusResponse>>> getAll(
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
            log.info("Fetching Requisition Status list page: {}, size: {}, timezone: {}",
                    pageable.getPageNumber(),
                    pageable.getPageSize(),
                    timezone);

            return ResponseEntity.ok(
                    ResponseHandler.success("Requisition Statuses fetched successfully",
                            useCase.getAll(pageable, searchTerm))
            );

        } catch (RuntimeException ex) {
            log.error("Fetching Requisition Status list failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Fetching Requisition Statuses failed", 409, ex),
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
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {

        try {
            log.info("Deleting Requisition Status with ID: {}", id);

            useCase.softDelete(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Requisition Status deleted successfully", null)
            );

        } catch (RuntimeException ex) {
            log.error("Requisition Status deletion failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Requisition Status deletion failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }
}
