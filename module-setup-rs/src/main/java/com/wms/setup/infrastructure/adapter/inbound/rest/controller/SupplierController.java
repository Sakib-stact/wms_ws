package com.wms.setup.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.setup.application.port.in.SupplierUseCase;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.supplier.SupplierCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.supplier.SupplierResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.supplier.SupplierUpdateRequest;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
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

@Tag(name = "Supplier", description = "Supplier management APIs")
@RestController
@RequestMapping("/api/v1/suppliers")
@RequiredArgsConstructor
@Slf4j
public class SupplierController {

    private final SupplierUseCase supplierUseCase;

    @Operation(
            summary = "Create supplier",
            description = "Creates a new supplier under a specific country"
    )
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<SupplierResponse>> create(
            @Valid @RequestBody SupplierCreateRequest request) {

        try {
            log.info("Creating supplier with code: {}", request.getSupplierCode());

            SupplierResponse response = supplierUseCase.create(request);

            return new ResponseEntity<>(
                    ResponseHandler.success("Supplier created successfully", response),
                    HttpStatus.CREATED
            );

        } catch (RuntimeException ex) {

            log.error("Supplier creation failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Supplier creation failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Update supplier",
            description = "Partially update existing supplier"
    )
    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<SupplierResponse>> update(
            @PathVariable Integer id,
            @Valid @RequestBody SupplierUpdateRequest request) {

        try {
            log.info("Updating supplier with ID: {}", id);

            SupplierResponse response = supplierUseCase.update(id, request);

            return ResponseEntity.ok(
                    ResponseHandler.success("Supplier updated successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Supplier update failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Supplier update failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Get supplier by ID",
            description = "Fetch supplier details by ID"
    )
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<SupplierResponse>> getById(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @PathVariable Integer id) {

        try {
            log.info("Fetching supplier with ID: {}", id);

            SupplierResponse response = supplierUseCase.getById(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Supplier fetched successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Fetching supplier failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Supplier not found", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @Operation(
            summary = "Get all suppliers",
            description = "Fetch paginated list of suppliers with optional search"
    )
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Page<SupplierResponse>>> getAll(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable,
            @RequestParam(required = false) String searchTerm) {

        log.info("Fetching all suppliers with page: {}, size: {}",
                pageable.getPageNumber(),
                pageable.getPageSize());

        Page<SupplierResponse> response =
                supplierUseCase.getAll(pageable, searchTerm);

        return ResponseEntity.ok(
                ResponseHandler.success("Suppliers fetched successfully", response)
        );
    }

    @Operation(
            summary = "Delete supplier",
            description = "Soft delete supplier by ID"
    )
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {

        try {
            log.info("Deleting supplier with ID: {}", id);

            supplierUseCase.softDelete(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Supplier deleted successfully", null)
            );

        } catch (RuntimeException ex) {

            log.error("Supplier deletion failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Supplier deletion failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }
}