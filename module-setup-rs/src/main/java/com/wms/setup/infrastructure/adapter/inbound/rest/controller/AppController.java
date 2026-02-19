package com.wms.setup.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.setup.application.port.in.AppUseCase;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.app.AppCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.app.AppResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.app.AppUpdateRequest;
import io.swagger.v3.oas.annotations.Operation;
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

@Tag(name = "App", description = "App management APIs")
@RestController
@RequestMapping("/api/v1/apps")
@RequiredArgsConstructor
@Slf4j
public class AppController {

    private final AppUseCase appUseCase;

    // ================= CREATE =================
    @Operation(summary = "Create new app", description = "Create a new app configuration")
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<AppResponse>> create(@Valid @RequestBody AppCreateRequest request) {

        try {
            log.info("Creating new app with code: {}", request.getAppCode());

            AppResponse response = appUseCase.create(request);
            return new ResponseEntity<>(
                    ResponseHandler.success("App created successfully", response),
                    HttpStatus.CREATED
            );

        } catch (RuntimeException ex) {
            log.error("App creation failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("App creation failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    // ================= UPDATE (PATCH) =================
    @Operation(summary = "Update app", description = "Partially update existing app")
    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<AppResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody AppUpdateRequest request) {

        try {
            log.info("Updating app with ID: {}", id);

            AppResponse response = appUseCase.update(id, request);
            return new ResponseEntity<>(
                    ResponseHandler.success("App updated successfully", response),
                    HttpStatus.OK
            );

        } catch (RuntimeException ex) {
            log.error("App update failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("App update failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    // ================= GET BY ID =================
    @Operation(summary = "Get app by ID", description = "Fetch app details by ID")
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<AppResponse>> getById(@PathVariable Long id) {

        try {
            log.info("Fetching app with ID: {}", id);

            AppResponse response = appUseCase.getById(id);
            return ResponseEntity.ok(
                    ResponseHandler.success("App fetched successfully", response)
            );

        } catch (RuntimeException ex) {
            log.error("Fetching app failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("App not found", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    // ================= GET ALL =================
    @Operation(summary = "Get all apps", description = "Fetch all apps with pagination")
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Page<AppResponse>>> getAll(
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {

        log.info("Fetching all apps");

        Page<AppResponse> response = appUseCase.getAll(pageable);
        return ResponseEntity.ok(
                ResponseHandler.success("Apps fetched successfully", response)
        );
    }

    // ================= DELETE =================
    @Operation(summary = "Delete app", description = "Delete app by ID")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {

        try {
            log.info("Deleting app with ID: {}", id);

            appUseCase.softDelete(id);
            return ResponseEntity.ok(
                    ResponseHandler.success("App deleted successfully", null)
            );

        } catch (RuntimeException ex) {
            log.error("App deletion failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("App deletion failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }
}
