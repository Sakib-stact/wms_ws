package com.wms.user.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.user.application.port.in.UserDesignationUseCase;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.userdesignation.UserDesignationAssignRequest;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.userdesignation.UserDesignationResponse;
import com.wms.user.infrastructure.adapter.inbound.rest.mapper.UserDesignationMapper;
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
import org.springframework.web.bind.annotation.*;

@Tag(name = "User Designation", description = "Assign / revoke designations for users")
@RestController
@RequestMapping("/api/v1/user-designations")
@RequiredArgsConstructor
@Slf4j
public class UserDesignationController {

    private final UserDesignationUseCase useCase;
    private final UserDesignationMapper  mapper;

    @Operation(summary = "Assign designation to user")
    @PostMapping
    public ResponseEntity<ApiResponse<UserDesignationResponse>> assign(
            @Valid @RequestBody UserDesignationAssignRequest request) {
        try {
            return new ResponseEntity<>(
                    ResponseHandler.success("Designation assigned successfully",
                            mapper.toResponse(useCase.assign(request))),
                    HttpStatus.CREATED);
        } catch (RuntimeException ex) {
            return new ResponseEntity<>(
                    ResponseHandler.error("Assignment failed", 409, ex),
                    HttpStatus.CONFLICT);
        }
    }

    @Operation(summary = "Get all designations of a user")
    @GetMapping("/by-user/{userId}")
    public ResponseEntity<ApiResponse<UserDesignationResponse>> getByUser(
            @PathVariable Long userId,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {
        Page<UserDesignationResponse> page = useCase.getByUserId(userId, pageable)
                .map(mapper::toResponse);
        return new ResponseEntity<>(
                ResponseHandler.success("User designations retrieved",
                        page.getContent(), page.getNumber(), page.getSize(),
                        page.getTotalElements(), page.getTotalPages()),
                HttpStatus.OK);
    }

    @Operation(summary = "Get all users of a designation")
    @GetMapping("/by-designation/{designationId}")
    public ResponseEntity<ApiResponse<UserDesignationResponse>> getByDesignation(
            @PathVariable Long designationId,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {
        Page<UserDesignationResponse> page = useCase.getByDesignationId(designationId, pageable)
                .map(mapper::toResponse);
        return new ResponseEntity<>(
                ResponseHandler.success("Designation users retrieved",
                        page.getContent(), page.getNumber(), page.getSize(),
                        page.getTotalElements(), page.getTotalPages()),
                HttpStatus.OK);
    }

    @Operation(summary = "Revoke designation assignment by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> revoke(@PathVariable Long id) {
        useCase.revoke(id);
        return new ResponseEntity<>(
                ResponseHandler.success("Designation assignment revoked"),
                HttpStatus.OK);
    }

    @Operation(summary = "Revoke by user and designation")
    @DeleteMapping("/revoke")
    public ResponseEntity<ApiResponse<Void>> revokeByUserAndDesignation(
            @RequestParam Long userId,
            @RequestParam Long designationId) {
        useCase.revokeByUserAndDesignation(userId, designationId);
        return new ResponseEntity<>(
                ResponseHandler.success("Designation assignment revoked"),
                HttpStatus.OK);
    }
}