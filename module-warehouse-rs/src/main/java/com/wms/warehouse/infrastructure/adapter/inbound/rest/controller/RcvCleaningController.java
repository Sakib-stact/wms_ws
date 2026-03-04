package com.wms.warehouse.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.warehouse.application.port.in.RcvCleaningUseCase;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvcleaning.RcvCleaningCreateRequest;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvcleaning.RcvCleaningResponse;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvcleaning.RcvCleaningUpdateRequest;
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

@Tag(name = "RcvCleaning", description = "Receiving Cleaning management APIs")
@RestController
@RequestMapping("/api/v1/rcv-cleanings")
@RequiredArgsConstructor
@Slf4j
public class RcvCleaningController {

    private final RcvCleaningUseCase useCase;

    @Operation(
            summary = "Create Rcv Cleaning",
            description = "Creates a new rcv cleaning record"
    )
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RcvCleaningResponse>> create(
            @Valid @RequestBody RcvCleaningCreateRequest request) {

        try {
            log.info("Creating cleaning record with process: {}", request.getProcessId());

            RcvCleaningResponse response = useCase.create(request);

            return new ResponseEntity<>(
                    ResponseHandler.success("Cleaning record created successfully", response),
                    HttpStatus.CREATED
            );

        } catch (RuntimeException ex) {

            log.error("Cleaning record creation failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Cleaning creation failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Update Rcv Cleaning",
            description = "Partially update existing rcv cleaning"
    )
    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RcvCleaningResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody RcvCleaningUpdateRequest request) {

        try {
            log.info("Updating cleaning record with ID: {}", id);

            RcvCleaningResponse response = useCase.update(id, request);

            return ResponseEntity.ok(
                    ResponseHandler.success("Cleaning record updated successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Cleaning update failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Cleaning update failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Get Rcv Cleaning by ID",
            description = "Fetch rcv cleaning details by ID"
    )
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<RcvCleaningResponse>> getById(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @PathVariable Long id) {

        try {
            log.info("Fetching cleaning record with ID: {} and timezone: {}", id, timezone);

            RcvCleaningResponse response = useCase.getById(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Cleaning record fetched successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Fetching cleaning record failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Cleaning record not found", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @Operation(
            summary = "Get All Rcv Cleanings",
            description = "Fetch paginated list of rcv cleanings with optional search"
    )
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Page<RcvCleaningResponse>>> getAll(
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
            log.info("Fetching cleaning records with page: {}, size: {}, timezone: {}",
                    pageable.getPageNumber(),
                    pageable.getPageSize(),
                    timezone);

            Page<RcvCleaningResponse> response = useCase.getAll(pageable, searchTerm);

            return ResponseEntity.ok(
                    ResponseHandler.success("Cleaning records fetched successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Fetching cleaning records failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Fetching cleaning records failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Delete Rcv Cleaning",
            description = "Soft delete rcv cleaning by ID"
    )
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {

        try {
            log.info("Deleting cleaning record with ID: {}", id);

            useCase.softDelete(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Cleaning record deleted successfully", null)
            );

        } catch (RuntimeException ex) {

            log.error("Cleaning record deletion failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Cleaning deletion failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }
}