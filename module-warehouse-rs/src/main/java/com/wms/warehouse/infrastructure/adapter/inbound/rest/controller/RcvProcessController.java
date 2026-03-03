package com.wms.warehouse.infrastructure.adapter.inbound.rest.controller;

import com.wms.warehouse.application.port.in.RcvProcessUseCase;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvprocess.RcvProcessCreateRequest;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvprocess.RcvProcessUpdateRequest;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvprocess.RcvProcessResponse;
import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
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

@Tag(name = "RcvProcess", description = "Receiving Process management APIs")
@RestController
@RequestMapping("/api/v1/rcv-processes")
@RequiredArgsConstructor
@Slf4j
public class RcvProcessController {

    private final RcvProcessUseCase useCase;

    @Operation(
            summary = "Create Receiving Process",
            description = "Creates a new receiving process entry"
    )
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RcvProcessResponse>> create(
            @Valid @RequestBody RcvProcessCreateRequest request) {

        try {
            log.info("Creating receiving process for requisition ID: {}", request.getReqId());

            RcvProcessResponse response = useCase.create(request);

            return new ResponseEntity<>(
                    ResponseHandler.success("Receiving process created successfully", response),
                    HttpStatus.CREATED
            );

        } catch (RuntimeException ex) {

            log.error("Receiving process creation failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Receiving process creation failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Update Receiving Process",
            description = "Partially update existing receiving process"
    )
    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RcvProcessResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody RcvProcessUpdateRequest request) {

        try {
            log.info("Updating receiving process with ID: {}", id);

            RcvProcessResponse response = useCase.update(id, request);

            return ResponseEntity.ok(
                    ResponseHandler.success("Receiving process updated successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Receiving process update failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Receiving process update failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Get Receiving Process by ID",
            description = "Fetch receiving process details by ID"
    )
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RcvProcessResponse>> getById(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @PathVariable Long id) {

        try {
            log.info("Fetching receiving process with ID: {} and timezone: {}", id, timezone);

            RcvProcessResponse response = useCase.getById(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Receiving process fetched successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Fetching receiving process failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Receiving process not found", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @Operation(
            summary = "Get All Receiving Processes",
            description = "Fetch paginated list of receiving processes with optional requisition filter"
    )
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Page<RcvProcessResponse>>> getAll(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable,
            @RequestParam(required = false) Long reqId) {

        try {
            log.info("Fetching receiving processes with page: {}, size: {}, timezone: {}",
                    pageable.getPageNumber(),
                    pageable.getPageSize(),
                    timezone);

            Page<RcvProcessResponse> response =
                    useCase.getAll(pageable, reqId);

            return ResponseEntity.ok(
                    ResponseHandler.success("Receiving processes fetched successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Fetching receiving processes failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Fetching receiving processes failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Delete Receiving Process",
            description = "Soft delete receiving process by ID"
    )
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {

        try {
            log.info("Deleting receiving process with ID: {}", id);

            useCase.softDelete(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Receiving process deleted successfully", null)
            );

        } catch (RuntimeException ex) {

            log.error("Receiving process deletion failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Receiving process deletion failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }
}