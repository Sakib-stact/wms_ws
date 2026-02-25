package com.wms.user.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.user.application.port.in.UserUseCase;
import com.wms.user.application.service.UserService;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.user.UserRegistrationRequest;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.user.UserResponse;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.user.UserUpdateRequest;
import com.wms.user.infrastructure.adapter.inbound.rest.mapper.UserMapper;
import com.wms.user.infrastructure.adapter.outbound.persistence.user.entity.UserEntity;
import com.wms.user.infrastructure.adapter.outbound.persistence.user.enums.UserStatus;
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

@Tag(name = "User", description = "User management APIs")
@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private final UserUseCase userUseCase;

    @Operation(summary = "Register a new user", description = "Public endpoint for user registration")
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponse>> register(@Valid @RequestBody UserRegistrationRequest request) {
        try {
            log.info("Registering new user: {}", request.getUserName());
            UserEntity user = userUseCase.register(request);
            return new ResponseEntity<>(
                    ResponseHandler.success("User registered successfully", UserMapper.toResponse(user)),
                    HttpStatus.CREATED
            );
        } catch (RuntimeException e) {
            log.error("User registration failed: {}", e.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("User registration failed", 409, e),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(summary = "Create a new user", description = "Create a new user (Admin only)")
    @PostMapping
//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse<UserResponse>> create(@Valid @RequestBody UserRegistrationRequest request) {
        try {
            log.info("Creating new user: {}", request.getUserName());
            UserEntity user = userUseCase.create(request);
            return new ResponseEntity<>(
                    ResponseHandler.success("User created successfully", UserMapper.toResponse(user)),
                    HttpStatus.CREATED
            );
        } catch (RuntimeException e) {
            log.error("User creation failed: {}", e.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("User creation failed", 409, e),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(summary = "Update user", description = "Update user details")
    @PatchMapping("/{id}")
//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<ApiResponse<UserResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody UserUpdateRequest request) {
        try {
            log.info("Updating user with ID: {}", id);
            UserEntity user = userUseCase.updatePartial(id, request);
            return new ResponseEntity<>(
                    ResponseHandler.success("User updated successfully", UserMapper.toResponse(user)),
                    HttpStatus.OK
            );
        } catch (RuntimeException e) {
            log.error("User update failed: {}", e.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("User update failed", 409, e),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(summary = "Get user by ID")
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<ApiResponse<UserResponse>> getById(@PathVariable Long id) {
        log.info("Fetching user with ID: {}", id);
        UserEntity user = userUseCase.getById(id);
        return new ResponseEntity<>(
                ResponseHandler.success("User retrieved successfully", UserMapper.toResponse(user)),
                HttpStatus.OK
        );
    }

    @Operation(summary = "Get user by username")
    @GetMapping("/by-username/{username}")
//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<ApiResponse<UserResponse>> getByUserName(@PathVariable String username) {
        log.info("Fetching user with username: {}", username);
        UserEntity user = userUseCase.getByUserName(username);
        return new ResponseEntity<>(
                ResponseHandler.success("User retrieved successfully", UserMapper.toResponse(user)),
                HttpStatus.OK
        );
    }

    @Operation(summary = "Get user by email for user fetching")
    @GetMapping("/by-email/{email}")
//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<ApiResponse<UserResponse>> getByEmail(@PathVariable String email) {
        log.info("Fetching user with email: {}", email);
        UserEntity user = userUseCase.getByEmail(email);
        return new ResponseEntity<>(
                ResponseHandler.success("User retrieved successfully", UserMapper.toResponse(user)),
                HttpStatus.OK
        );
    }

    @Operation(summary = "Get user by code")
    @GetMapping("/by-code/{code}")
//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<ApiResponse<UserResponse>> getByUserCode(@PathVariable String code) {
        log.info("Fetching user with code: {}", code);
        UserEntity user = userUseCase.getByUserCode(code);
        return new ResponseEntity<>(
                ResponseHandler.success("User retrieved successfully", UserMapper.toResponse(user)),
                HttpStatus.OK
        );
    }

    @Operation(summary = "List all users")
    @GetMapping
//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<ApiResponse<UserResponse>> list(@ParameterObject @PageableDefault(size = 20) Pageable pageable) {
        log.info("Fetching all users with pagination");
        Page<UserResponse> page = userUseCase.list(pageable).map(UserMapper::toResponse);
        return new ResponseEntity<>(
                ResponseHandler.success(
                        "Users retrieved successfully",
                        page.getContent(),
                        page.getNumber(),
                        page.getSize(),
                        page.getTotalElements(),
                        page.getTotalPages()
                ),
                HttpStatus.OK
        );
    }

    @Operation(summary = "Search users")
    @GetMapping("/search")
//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<ApiResponse<UserResponse>> search(
            @RequestParam(name = "q", required = false) String searchTerm,
            @PageableDefault(size = 20) Pageable pageable) {
        log.info("Searching users with term: {}", searchTerm);
        Page<UserResponse> page = userUseCase.search(searchTerm, pageable).map(UserMapper::toResponse);
        return new ResponseEntity<>(
                ResponseHandler.success(
                        "Users retrieved successfully",
                        page.getContent(),
                        page.getNumber(),
                        page.getSize(),
                        page.getTotalElements(),
                        page.getTotalPages()
                ),
                HttpStatus.OK
        );
    }

    @Operation(summary = "Delete user")
    @DeleteMapping("/{id}")
//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse<UserResponse>> delete(@PathVariable Long id) {
        log.info("Deleting user with ID: {}", id);
        userUseCase.softDelete(id);
        return new ResponseEntity<>(
                ResponseHandler.success("User deleted successfully"),
                HttpStatus.OK
        );
    }

    @Operation(summary = "Change user status")
    @PatchMapping("/{id}/status")
//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse<UserResponse>> changeStatus(
            @PathVariable Long id,
            @RequestParam UserStatus status) {
        log.info("Changing user status for ID: {} to {}", id, status);
        UserEntity user = userUseCase.changeStatus(id, status);
        return new ResponseEntity<>(
                ResponseHandler.success("User status changed successfully", UserMapper.toResponse(user)),
                HttpStatus.OK
        );
    }
}