package com.wms.warehouse.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.warehouse.application.port.in.DocumentUseCase;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.document.*;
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

@RestController
@RequestMapping("/api/v1/documents")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Document", description = "Document management APIs")
public class DocumentController {

    private final DocumentUseCase useCase;

    @Operation(
            summary = "Create Document",
            description = "Creates a new document record"
    )
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<DocumentResponse>> create(
            @Valid @RequestBody DocumentCreateRequest request) {

        try {
            log.info("Creating Document for ReqId: {}", request.getReqId());

            DocumentResponse response = useCase.create(request);

            return new ResponseEntity<>(
                    ResponseHandler.success("Document created successfully", response),
                    HttpStatus.CREATED
            );

        } catch (RuntimeException ex) {

            log.error("Document creation failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Document creation failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Update Document",
            description = "Partially update document"
    )
    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<DocumentResponse>> update(
            @PathVariable Integer id,
            @Valid @RequestBody DocumentUpdateRequest request) {

        try {
            log.info("Updating Document ID: {}", id);

            DocumentResponse response = useCase.update(id, request);

            return ResponseEntity.ok(
                    ResponseHandler.success("Document updated successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Document update failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Document update failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Get Document by ID",
            description = "Fetch document details by ID"
    )
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<DocumentResponse>> getById(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @PathVariable Integer id) {

        try {
            log.info("Fetching Document ID: {} with timezone: {}", id, timezone);

            DocumentResponse response = useCase.getById(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Document fetched successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Fetching Document failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Document not found", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @Operation(
            summary = "Get All Documents",
            description = "Fetch paginated list of documents"
    )
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Page<DocumentResponse>>> getAll(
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
            log.info("Fetching Documents page: {}, size: {}, timezone: {}",
                    pageable.getPageNumber(),
                    pageable.getPageSize(),
                    timezone);

            Page<DocumentResponse> response =
                    useCase.getAll(pageable, searchTerm);

            return ResponseEntity.ok(
                    ResponseHandler.success("Documents fetched successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Fetching Documents failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Fetching Documents failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Delete Document",
            description = "Soft delete document by ID"
    )
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {

        try {
            log.info("Deleting Document ID: {}", id);

            useCase.softDelete(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Document deleted successfully", null)
            );

        } catch (RuntimeException ex) {

            log.error("Document deletion failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Document deletion failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }
}
