package com.wms.setup.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.setup.application.port.in.PriorityUseCase;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.priority.PriorityCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.priority.PriorityResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.priority.PriorityUpdateRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.web.PageableDefault;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;

@Tag(name = "Priority", description = "Priority management APIs")
@RestController
@RequestMapping("/api/v1/priorities")
@RequiredArgsConstructor
@Slf4j
public class PriorityController {

    private final PriorityUseCase priorityUseCase;

    @Operation(summary = "Create priority",
            description = "Create new priority configuration")
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<PriorityResponse>> create(
            @Valid @RequestBody PriorityCreateRequest request) {

        try {
            log.info("Creating priority with code: {}", request.getPriorityCode());

            PriorityResponse response = priorityUseCase.create(request);

            return new ResponseEntity<>(
                    ResponseHandler.success("Priority created successfully", response),
                    HttpStatus.CREATED
            );

        } catch (RuntimeException ex) {

            log.error("Priority creation failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Priority creation failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(summary = "Update priority",
            description = "Partially update existing priority")
    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<PriorityResponse>> update(
            @PathVariable Integer id,
            @Valid @RequestBody PriorityUpdateRequest request) {

        try {
            log.info("Updating priority with ID: {}", id);

            PriorityResponse response = priorityUseCase.update(id, request);

            return ResponseEntity.ok(
                    ResponseHandler.success("Priority updated successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Priority update failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Priority update failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(summary = "Get priority by ID",
            description = "Fetch priority details by ID")
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<PriorityResponse>> getById(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @PathVariable Integer id) {

        try {
            log.info("Fetching priority with ID: {}", id);

            PriorityResponse response = priorityUseCase.getById(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Priority fetched successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Fetching priority failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Priority not found", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @Operation(summary = "Get all priorities",
            description = "Fetch paginated list of priorities with optional search")
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Page<PriorityResponse>>> getAll(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable,
            @RequestParam(required = false) String searchTerm) {

        log.info("Fetching all priorities with page: {}, size: {}",
                pageable.getPageNumber(),
                pageable.getPageSize());

        Page<PriorityResponse> response =
                priorityUseCase.getAll(pageable, searchTerm);

        return ResponseEntity.ok(
                ResponseHandler.success("Priorities fetched successfully", response)
        );
    }

    @Operation(summary = "Delete priority",
            description = "Soft delete priority by ID")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {

        try {
            log.info("Deleting priority with ID: {}", id);

            priorityUseCase.softDelete(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Priority deleted successfully", null)
            );

        } catch (RuntimeException ex) {

            log.error("Priority deletion failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Priority deletion failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }
}
