package com.wms.warehouse.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.warehouse.domain.port.inbound.BayUseCase;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.bay.BayItem;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.bay.BayResponse;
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
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Bay", description = "Bay management APIs")
@RestController
@RequestMapping("/api/v1/bay")
@RequiredArgsConstructor
@Slf4j
public class BayController {

    private final BayUseCase bayUseCase;

    @Operation(summary = "Create new Bay", description = "Create a new Bay under a row")
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<List<BayResponse>>> createBay(@Valid @RequestBody List<@Valid BayItem> bays ) {
        try {
            List<BayResponse> response = bayUseCase.create(bays);
            return new ResponseEntity<>(
                    ResponseHandler.success("Bay created successfully", response),
                    HttpStatus.CREATED
            );
        } catch (RuntimeException ex) {
            log.error("Bay creation failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Bay creation failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }



    @Operation(summary = "Get all Bays", description = "Retrieve all bays with pagination")
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<BayResponse>> getAll(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @ParameterObject @PageableDefault(size = 20,sort = "createdAt",direction = Sort.Direction.DESC) Pageable pageable) {
        log.info("Fetching all bays - page: {}, size: {}", pageable.getPageNumber(), pageable.getPageSize());

        Page<BayResponse> response = bayUseCase.getAll(pageable);
        return new ResponseEntity<>(
                ResponseHandler.success("Bays fetched successfully", response.getContent(),response.getNumber(),response.getSize(),response.getTotalElements(),response.getTotalPages()),HttpStatus.OK);

    }

    @Operation(summary = "Get bay by ID", description = "Retrieve a bay by its ID")
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<BayResponse>> getById(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @PathVariable Long id) {
        try {
            log.info("Fetching bay with ID: {}", id);

            BayResponse response = bayUseCase.getById(id);
            return ResponseEntity.ok(
                    ResponseHandler.success("Bay fetched successfully", response)
            );
        } catch (RuntimeException ex) {
            log.error("Fetching bay failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("bay not found", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @Operation(summary = "Get bays by roomId", description = "Retrieve all bays under a specific room")
    @GetMapping("/bays/{rowId}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<BayResponse>> getAllByRowId(
            @PathVariable Long rowId,
            @ParameterObject @PageableDefault(size = 20,sort = "createdAt",direction = Sort.Direction.DESC) Pageable pageable) {
        log.info("Fetching bays for row ID: {}", rowId);

        Page<BayResponse> response = bayUseCase.getAllByRowId(rowId, pageable);
        return new ResponseEntity<>(
                ResponseHandler.success("Bays fetched successfully", response.getContent(),response.getNumber(),response.getSize(),response.getTotalElements(),response.getTotalPages()),HttpStatus.OK);
    }

    @Operation(summary = "Delete bay by ID", description = "Delete a bay by its ID")
    @GetMapping("/delete/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<BayResponse>> hardDeleteById(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @PathVariable Long id) {
        try {
            log.info("Fetching bay with ID: {}", id);

            BayResponse response = bayUseCase.deleteById(id);
            return ResponseEntity.ok(
                    ResponseHandler.success("Bay deleted successfully")
            );
        } catch (RuntimeException ex) {
            log.error("Deleting bay failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("bay not found", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }


}
