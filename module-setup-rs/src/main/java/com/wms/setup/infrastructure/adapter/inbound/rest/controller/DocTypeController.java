package com.wms.setup.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.setup.application.port.in.DocTypeUseCase;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.doctype.DocTypeCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.doctype.DocTypeResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.doctype.DocTypeUpdateRequest;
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

@Tag(name = "DocType", description = "Document Type management APIs")
@RestController
@RequestMapping("/api/v1/doc-types")
@RequiredArgsConstructor
@Slf4j
public class DocTypeController {

    private final DocTypeUseCase useCase;

    @Operation(
            summary = "Create Document Type",
            description = "Creates a new document type configuration"
    )
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<DocTypeResponse>> create(
            @Valid @RequestBody DocTypeCreateRequest request) {

        try {
            log.info("Creating document type with code: {}", request.getDocTypeCode());

            DocTypeResponse response = useCase.create(request);

            return new ResponseEntity<>(
                    ResponseHandler.success("Document type created successfully", response),
                    HttpStatus.CREATED
            );

        } catch (RuntimeException ex) {

            log.error("Document type creation failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Document type creation failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Update Document Type",
            description = "Partially update existing document type"
    )
    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<DocTypeResponse>> update(
            @PathVariable Integer id,
            @Valid @RequestBody DocTypeUpdateRequest request) {

        try {
            log.info("Updating document type with ID: {}", id);

            DocTypeResponse response = useCase.update(id, request);

            return ResponseEntity.ok(
                    ResponseHandler.success("Document type updated successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Document type update failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Document type update failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Get Document Type by ID",
            description = "Fetch document type details by ID"
    )
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<DocTypeResponse>> getById(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @PathVariable Integer id) {

        try {
            log.info("Fetching document type with ID: {} and timezone: {}", id, timezone);

            DocTypeResponse response = useCase.getById(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Document type fetched successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Fetching document type failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Document type not found", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @Operation(
            summary = "Get All Document Types",
            description = "Fetch paginated list of document types with optional search"
    )
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Page<DocTypeResponse>>> getAll(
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
            log.info("Fetching document types with page: {}, size: {}, timezone: {}",
                    pageable.getPageNumber(),
                    pageable.getPageSize(),
                    timezone);

            Page<DocTypeResponse> response =
                    useCase.getAll(pageable, searchTerm);

            return ResponseEntity.ok(
                    ResponseHandler.success("Document types fetched successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Fetching document types failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Fetching document types failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Delete Document Type",
            description = "Soft delete document type by ID"
    )
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {

        try {
            log.info("Deleting document type with ID: {}", id);

            useCase.softDelete(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Document type deleted successfully", null)
            );

        } catch (RuntimeException ex) {

            log.error("Document type deletion failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Document type deletion failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }
}