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
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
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
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Tag(name = "User", description = "User management APIs")
@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private final UserUseCase userUseCase;
    private final UserService userService;
    private final UserMapper userMapper;

    // -------------------------------------------------------------------------
    // Register (public)
    // -------------------------------------------------------------------------

    @Operation(summary = "Register a new user", description = "Public endpoint for user registration")
    @PostMapping(value = "/register", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<UserResponse>> register(
            @Parameter(
                    description = "User data as JSON",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = UserRegistrationRequest.class)
                    )
            )
            @Valid @RequestPart("user") UserRegistrationRequest request,

            @Parameter(
                    description = "Profile photo (jpg, jpeg, png, webp - max 5MB)",
                    content = @Content(mediaType = MediaType.APPLICATION_OCTET_STREAM_VALUE)
            )
            @RequestPart(value = "profilePhoto", required = false) MultipartFile profilePhoto) {

        try {
            log.info("Registering new user: {}", request.getUserName());
            UserEntity user = userUseCase.register(request, profilePhoto);
            return new ResponseEntity<>(
                    ResponseHandler.success("User registered successfully", userService.toUserResponse(user)),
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

    // -------------------------------------------------------------------------
    // Create user with optional profile photo (multipart)
    // -------------------------------------------------------------------------

    @Operation(summary = "Create user with optional profile photo")
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse<UserResponse>> create(
            @Parameter(
                    description = "User data as JSON",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = UserRegistrationRequest.class)
                    )
            )
            @Valid @RequestPart("user") UserRegistrationRequest request,

            @Parameter(
                    description = "Profile photo (jpg, jpeg, png, webp - max 5MB)",
                    content = @Content(mediaType = MediaType.APPLICATION_OCTET_STREAM_VALUE)
            )
            @RequestPart(value = "profilePhoto", required = false) MultipartFile profilePhoto) {

        try {
            log.info("Creating new user: {}", request.getUserName());
            UserEntity saved = userUseCase.register(request, profilePhoto);
            return new ResponseEntity<>(
                    ResponseHandler.success("User created successfully", userService.toUserResponse(saved)),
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

    // -------------------------------------------------------------------------
    // Update profile photo
    // -------------------------------------------------------------------------

    @Operation(summary = "Update user profile photo")
    @PatchMapping(value = "/{id}/photo", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<ApiResponse<UserResponse>> updatePhoto(
            @PathVariable Long id,
            @Parameter(
                    description = "New profile photo (jpg, jpeg, png, webp - max 5MB)",
                    content = @Content(mediaType = MediaType.APPLICATION_OCTET_STREAM_VALUE)
            )
            @RequestPart("photo") MultipartFile photo) {

        try {
            log.info("Updating profile photo for user ID: {}", id);
            UserEntity updated = userService.updateProfilePhoto(id, photo);
            return new ResponseEntity<>(
                    ResponseHandler.success("Profile photo updated successfully", userService.toUserResponse(updated)),
                    HttpStatus.OK
            );
        } catch (RuntimeException e) {
            log.error("Profile photo update failed: {}", e.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Profile photo update failed", 400, e),
                    HttpStatus.BAD_REQUEST
            );
        }
    }

    // -------------------------------------------------------------------------
    // Update user details
    // -------------------------------------------------------------------------

    @Operation(summary = "Update user", description = "Update user details")
    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<ApiResponse<UserResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody UserUpdateRequest request) {
        try {
            log.info("Updating user with ID: {}", id);
            UserEntity user = userUseCase.updatePartial(id, request);
            return new ResponseEntity<>(
                    ResponseHandler.success("User updated successfully", userMapper.toResponse(user)),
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

    // -------------------------------------------------------------------------
    // Get endpoints
    // -------------------------------------------------------------------------

    @Operation(summary = "Get user by ID")
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<ApiResponse<UserResponse>> getById(@PathVariable Long id) {
        log.info("Fetching user with ID: {}", id);
        UserEntity user = userUseCase.getById(id);
        return new ResponseEntity<>(
                ResponseHandler.success("User retrieved successfully", userMapper.toResponse(user)),
                HttpStatus.OK
        );
    }

    @Operation(summary = "Get user by username")
    @GetMapping("/by-username/{username}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<ApiResponse<UserResponse>> getByUserName(@PathVariable String username) {
        log.info("Fetching user with username: {}", username);
        UserEntity user = userUseCase.getByUserName(username);
        return new ResponseEntity<>(
                ResponseHandler.success("User retrieved successfully", userMapper.toResponse(user)),
                HttpStatus.OK
        );
    }

    @Operation(summary = "Get user by email")
    @GetMapping("/by-email/{email}")
    public ResponseEntity<ApiResponse<UserResponse>> getByEmail(@PathVariable String email) {
        log.info("Fetching user with email: {}", email);
        UserEntity user = userUseCase.getByEmail(email);
        return new ResponseEntity<>(
                ResponseHandler.success("User retrieved successfully", userMapper.toResponse(user)),
                HttpStatus.OK
        );
    }

    @Operation(summary = "Get user by code")
    @GetMapping("/by-code/{code}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<ApiResponse<UserResponse>> getByUserCode(@PathVariable String code) {
        log.info("Fetching user with code: {}", code);
        UserEntity user = userUseCase.getByUserCode(code);
        return new ResponseEntity<>(
                ResponseHandler.success("User retrieved successfully", userMapper.toResponse(user)),
                HttpStatus.OK
        );
    }

    // -------------------------------------------------------------------------
    // List / Search
    // -------------------------------------------------------------------------

    @Operation(summary = "List all users")
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<ApiResponse<UserResponse>> list(
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {
        log.info("Fetching all users with pagination");
        Page<UserResponse> page = userUseCase.list(pageable).map(userMapper::toResponse);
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
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<ApiResponse<UserResponse>> search(
            @RequestParam(name = "q", required = false) String searchTerm,
            @PageableDefault(size = 20) Pageable pageable) {
        log.info("Searching users with term: {}", searchTerm);
        Page<UserResponse> page = userUseCase.search(searchTerm, pageable).map(userMapper::toResponse);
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

    // -------------------------------------------------------------------------
    // Delete / Status
    // -------------------------------------------------------------------------

    @Operation(summary = "Delete user (Soft)")
    @DeleteMapping("soft/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse<UserResponse>> delete(@PathVariable Long id) {
        log.info("Deleting (soft) user with ID: {}", id);
        userUseCase.softDelete(id);
        return new ResponseEntity<>(
                ResponseHandler.success("User deleted successfully"),
                HttpStatus.OK
        );
    }

    @Operation(summary = "Delete user (Hard)")
    @DeleteMapping("hard/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse<UserResponse>> hardDelete(@PathVariable Long id) {
        log.info("Deleting user with ID: {}", id);
        userUseCase.hardDelete(id);
        return new ResponseEntity<>(
                ResponseHandler.success("User deleted successfully"),
                HttpStatus.OK
        );
    }



    @Operation(summary = "Change user status")
    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse<UserResponse>> changeStatus(
            @PathVariable Long id,
            @RequestParam UserStatus status) {
        log.info("Changing user status for ID: {} to {}", id, status);
        UserEntity user = userUseCase.changeStatus(id, status);
        return new ResponseEntity<>(
                ResponseHandler.success("User status changed successfully", userMapper.toResponse(user)),
                HttpStatus.OK
        );
    }
}