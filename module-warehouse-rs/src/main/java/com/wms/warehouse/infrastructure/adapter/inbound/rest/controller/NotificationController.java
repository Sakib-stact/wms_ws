package com.wms.warehouse.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.warehouse.application.port.in.NotificationUseCase;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.notification.*;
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
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Notification", description = "Notification management APIs")
public class NotificationController {

    private final NotificationUseCase useCase;

    @Operation(
            summary = "Create Notification",
            description = "Creates a new notification record"
    )
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<NotificationResponse>> create(
            @Valid @RequestBody NotificationCreateRequest request) {

        try {
            log.info("Creating Notification for ReqId: {}", request.getReqId());

            NotificationResponse response = useCase.create(request);

            return new ResponseEntity<>(
                    ResponseHandler.success("Notification created successfully", response),
                    HttpStatus.CREATED
            );

        } catch (RuntimeException ex) {

            log.error("Notification creation failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Notification creation failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Update Notification",
            description = "Partially update notification"
    )
    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<NotificationResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody NotificationUpdateRequest request) {

        try {
            log.info("Updating Notification ID: {}", id);

            NotificationResponse response = useCase.update(id, request);

            return ResponseEntity.ok(
                    ResponseHandler.success("Notification updated successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Notification update failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Notification update failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Get Notification by ID",
            description = "Fetch notification details by ID"
    )
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<NotificationResponse>> getById(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @PathVariable Long id) {

        try {
            log.info("Fetching Notification ID: {} with timezone: {}", id, timezone);

            NotificationResponse response = useCase.getById(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Notification fetched successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Fetching Notification failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Notification not found", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @Operation(
            summary = "Get All Notifications",
            description = "Fetch paginated list of notifications"
    )
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Page<NotificationResponse>>> getAll(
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
            log.info("Fetching Notifications page: {}, size: {}, timezone: {}",
                    pageable.getPageNumber(),
                    pageable.getPageSize(),
                    timezone);

            Page<NotificationResponse> response =
                    useCase.getAll(pageable, searchTerm);

            return ResponseEntity.ok(
                    ResponseHandler.success("Notifications fetched successfully", response)
            );

        } catch (RuntimeException ex) {

            log.error("Fetching Notifications failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Fetching Notifications failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(
            summary = "Delete Notification",
            description = "Soft delete notification by ID"
    )
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {

        try {
            log.info("Deleting Notification ID: {}", id);

            useCase.softDelete(id);

            return ResponseEntity.ok(
                    ResponseHandler.success("Notification deleted successfully", null)
            );

        } catch (RuntimeException ex) {

            log.error("Notification deletion failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Notification deletion failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }
}