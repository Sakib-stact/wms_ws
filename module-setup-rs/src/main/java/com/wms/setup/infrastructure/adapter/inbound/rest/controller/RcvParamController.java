package com.wms.setup.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.setup.application.port.in.RcvParamUseCase;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.rcvparam.RcvParamCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.rcvparam.RcvParamResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.rcvparam.RcvParamUpdateRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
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
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;

@Tag(name = "RCV Param", description = "Receiving Parameter management APIs")
@RestController
@RequestMapping("/api/v1/rcv-params")
@RequiredArgsConstructor
@Slf4j
public class RcvParamController {

    private final RcvParamUseCase useCase;

    @Operation(
            summary = "Create RCV Parameter",
            description = "Creates a new receiving parameter configuration"
    )
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RcvParamResponse>> create(
            @Valid @RequestBody RcvParamCreateRequest request) {

        try {
            log.info("Creating RCV param with code: {}", request.getParamCode());

            RcvParamResponse response = useCase.create(request);

            return new ResponseEntity<>(
                    ResponseHandler.success("RCV param created successfully", response),
                    HttpStatus.CREATED
            );

        } catch (RuntimeException ex) {

            log.error("RCV param creation failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("RCV param creation failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Update RCV Parameter",
            description = "Partially update existing receiving parameter"
    )
    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RcvParamResponse>> update(
            @PathVariable Integer id,
            @Valid @RequestBody RcvParamUpdateRequest request) {

        try {
            log.info("Updating RCV param with ID: {}", id);

            RcvParamResponse response = useCase.update(id, request);

            return ResponseEntity.ok(
                    ResponseHandler.success("RCV param updated successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("RCV param update failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("RCV param update failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Get RCV Parameter by ID",
            description = "Fetch receiving parameter details by ID"
    )
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RcvParamResponse>> getById(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @PathVariable Integer id) {

        try {
            log.info("Fetching RCV param with ID: {} and timezone: {}", id, timezone);

            RcvParamResponse response = useCase.getById(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("RCV param fetched successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Fetching RCV param failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("RCV param not found", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @Operation(
            summary = "Get All RCV Parameters",
            description = "Fetch paginated list of receiving parameters with optional search"
    )
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Page<RcvParamResponse>>> getAll(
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
            log.info("Fetching RCV params with page: {}, size: {}, timezone: {}",
                    pageable.getPageNumber(),
                    pageable.getPageSize(),
                    timezone);

            Page<RcvParamResponse> response =
                    useCase.getAll(pageable, searchTerm);

            return ResponseEntity.ok(
                    ResponseHandler.success("RCV params fetched successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Fetching RCV params failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Fetching RCV params failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Delete RCV Parameter",
            description = "Soft delete receiving parameter by ID"
    )
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {

        try {
            log.info("Deleting RCV param with ID: {}", id);

            useCase.softDelete(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("RCV param deleted successfully", null)
            );

        } catch (RuntimeException ex) {

            log.error("RCV param deletion failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("RCV param deletion failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }
}