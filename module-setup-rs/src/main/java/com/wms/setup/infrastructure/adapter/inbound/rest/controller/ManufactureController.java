package com.wms.setup.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.setup.application.port.in.ManufactureUseCase;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.manufacture.ManufactureCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.manufacture.ManufactureResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.manufacture.ManufactureUpdateRequest;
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

@Tag(name = "Manufacture", description = "Manufacture management APIs")
@RestController
@RequestMapping("/api/v1/manufactures")
@RequiredArgsConstructor
@Slf4j
public class ManufactureController {

    private final ManufactureUseCase manufactureUseCase;

    @Operation(summary = "Create manufacture",
            description = "Creates a new manufacture under a specific country")
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<ManufactureResponse>> create(
            @Valid @RequestBody ManufactureCreateRequest request) {

        try {
            log.info("Creating manufacture with code: {}", request.getMfCode());

            ManufactureResponse response = manufactureUseCase.create(request);

            return new ResponseEntity<>(
                    ResponseHandler.success("Manufacture created successfully", response),
                    HttpStatus.CREATED
            );

        } catch (RuntimeException ex) {

            log.error("Manufacture creation failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Manufacture creation failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(summary = "Update manufacture",
            description = "Partially update existing manufacture")
    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<ManufactureResponse>> update(
            @PathVariable Integer id,
            @Valid @RequestBody ManufactureUpdateRequest request) {

        try {
            log.info("Updating manufacture with ID: {}", id);

            ManufactureResponse response = manufactureUseCase.update(id, request);

            return ResponseEntity.ok(
                    ResponseHandler.success("Manufacture updated successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Manufacture update failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Manufacture update failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(summary = "Get manufacture by ID",
            description = "Fetch manufacture details by ID")
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<ManufactureResponse>> getById(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @PathVariable Integer id) {

        try {
            log.info("Fetching manufacture with ID: {}", id);

            ManufactureResponse response = manufactureUseCase.getById(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Manufacture fetched successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Fetching manufacture failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Manufacture not found", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @Operation(summary = "Get all manufactures",
            description = "Fetch paginated list of manufactures with optional search")
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Page<ManufactureResponse>>> getAll(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable,
            @RequestParam(required = false) String searchTerm) {

        log.info("Fetching all manufactures with page: {}, size: {}",
                pageable.getPageNumber(),
                pageable.getPageSize());

        Page<ManufactureResponse> response =
                manufactureUseCase.getAll(pageable, searchTerm);

        return ResponseEntity.ok(
                ResponseHandler.success("Manufactures fetched successfully", response)
        );
    }

    @Operation(summary = "Delete manufacture",
            description = "Soft delete manufacture by ID")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {

        try {
            log.info("Deleting manufacture with ID: {}", id);

            manufactureUseCase.softDelete(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Manufacture deleted successfully", null)
            );

        } catch (RuntimeException ex) {

            log.error("Manufacture deletion failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Manufacture deletion failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }
}