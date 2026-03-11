package com.wms.user.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.user.application.port.in.UserDepartmentUseCase;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.userdepartment.UserDepartmentAssignRequest;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.userdepartment.UserDepartmentResponse;
import com.wms.user.infrastructure.adapter.inbound.rest.mapper.UserDepartmentMapper;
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

@Tag(name = "User Department", description = "Assign / revoke departments for users")
@RestController
@RequestMapping("/api/v1/user-departments")
@RequiredArgsConstructor
@Slf4j
public class UserDepartmentController {

    private final UserDepartmentUseCase useCase;
    private final UserDepartmentMapper  mapper;

    @Operation(summary = "Assign department to user")
    @PostMapping
    public ResponseEntity<ApiResponse<UserDepartmentResponse>> assign(
            @Valid @RequestBody UserDepartmentAssignRequest request) {
        try {
            return new ResponseEntity<>(
                    ResponseHandler.success("Department assigned successfully",
                            mapper.toResponse(useCase.assign(request))),
                    HttpStatus.CREATED);
        } catch (RuntimeException ex) {
            return new ResponseEntity<>(
                    ResponseHandler.error("Assignment failed", 409, ex),
                    HttpStatus.CONFLICT);
        }
    }

    @Operation(summary = "Get all departments of a user")
    @GetMapping("/by-user/{userId}")
    public ResponseEntity<ApiResponse<UserDepartmentResponse>> getByUser(
            @PathVariable Long userId,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {
        Page<UserDepartmentResponse> page = useCase.getByUserId(userId, pageable)
                .map(mapper::toResponse);
        return new ResponseEntity<>(
                ResponseHandler.success("User departments retrieved",
                        page.getContent(), page.getNumber(), page.getSize(),
                        page.getTotalElements(), page.getTotalPages()),
                HttpStatus.OK);
    }

    @Operation(summary = "Get all users of a department")
    @GetMapping("/by-dept/{deptId}")
    public ResponseEntity<ApiResponse<UserDepartmentResponse>> getByDept(
            @PathVariable Integer deptId,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {
        Page<UserDepartmentResponse> page = useCase.getByDeptId(deptId, pageable)
                .map(mapper::toResponse);
        return new ResponseEntity<>(
                ResponseHandler.success("Department users retrieved",
                        page.getContent(), page.getNumber(), page.getSize(),
                        page.getTotalElements(), page.getTotalPages()),
                HttpStatus.OK);
    }

    @Operation(summary = "Revoke department assignment by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> revoke(@PathVariable Long id) {
        useCase.revoke(id);
        return new ResponseEntity<>(
                ResponseHandler.success("Department assignment revoked"),
                HttpStatus.OK);
    }

    @Operation(summary = "Revoke by user and department")
    @DeleteMapping("/revoke")
    public ResponseEntity<ApiResponse<Void>> revokeByUserAndDept(
            @RequestParam Long userId,
            @RequestParam Integer deptId) {
        useCase.revokeByUserAndDept(userId, deptId);
        return new ResponseEntity<>(
                ResponseHandler.success("Department assignment revoked"),
                HttpStatus.OK);
    }
}