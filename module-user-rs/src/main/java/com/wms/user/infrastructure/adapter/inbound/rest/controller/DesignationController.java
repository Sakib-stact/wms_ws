package com.wms.user.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.user.application.port.in.DesignationUseCase;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.designation.DesignationCreateRequest;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.designation.DesignationResponse;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.designation.DesignationUpdateRequest;
import com.wms.user.infrastructure.adapter.inbound.rest.mapper.DesignationMapper;
import com.wms.user.infrastructure.adapter.outbound.persistence.designation.entity.DesignationEntity;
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

@Tag(name = "Designation", description = "Designation management APIs")
@RestController
@RequestMapping("/api/v1/designations")
@RequiredArgsConstructor
@Slf4j
public class DesignationController {

    private final DesignationUseCase designationUseCase;

    @Operation(summary = "Create a new designation", description = "Create a new designation (Admin only)")
    @PostMapping
//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse<DesignationResponse>> create(@Valid @RequestBody DesignationCreateRequest request) {
        try {
            log.info("Creating new designation: {}", request.getDesigCode());
            DesignationEntity designation = designationUseCase.create(request);
            return new ResponseEntity<>(
                    ResponseHandler.success("Designation created successfully", DesignationMapper.toResponse(designation)),
                    HttpStatus.CREATED
            );
        } catch (RuntimeException e) {
            log.error("Designation creation failed: {}", e.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Designation creation failed", 409, e),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(summary = "Update designation", description = "Update designation details")
    @PatchMapping("/{id}")
//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<ApiResponse<DesignationResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody DesignationUpdateRequest request) {
        try {
            log.info("Updating designation with ID: {}", id);
            DesignationEntity designation = designationUseCase.updatePartial(id, request);
            return new ResponseEntity<>(
                    ResponseHandler.success("Designation updated successfully", DesignationMapper.toResponse(designation)),
                    HttpStatus.OK
            );
        } catch (RuntimeException e) {
            log.error("Designation update failed: {}", e.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Designation update failed", 409, e),
                    HttpStatus.CONFLICT
            );
        }
    }

    @Operation(summary = "Get designation by ID")
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<ApiResponse<DesignationResponse>> getById(@PathVariable Long id) {
        log.info("Fetching designation with ID: {}", id);
        DesignationEntity designation = designationUseCase.getById(id);
        return new ResponseEntity<>(
                ResponseHandler.success("Designation retrieved successfully", DesignationMapper.toResponse(designation)),
                HttpStatus.OK
        );
    }

    @Operation(summary = "Get designation by code")
    @GetMapping("/by-code/{code}")
//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<ApiResponse<DesignationResponse>> getByDesigCode(@PathVariable String code) {
        log.info("Fetching designation with code: {}", code);
        DesignationEntity designation = designationUseCase.getByDesigCode(code);
        return new ResponseEntity<>(
                ResponseHandler.success("Designation retrieved successfully", DesignationMapper.toResponse(designation)),
                HttpStatus.OK
        );
    }

    @Operation(summary = "List all designations")
    @GetMapping
//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<ApiResponse<DesignationResponse>> list(
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {
        log.info("Fetching all designations with pagination");
        Page<DesignationResponse> page = designationUseCase.list(pageable).map(DesignationMapper::toResponse);
        return new ResponseEntity<>(
                ResponseHandler.success(
                        "Designations retrieved successfully",
                        page.getContent(),
                        page.getNumber(),
                        page.getSize(),
                        page.getTotalElements(),
                        page.getTotalPages()
                ),
                HttpStatus.OK
        );
    }

    @Operation(summary = "Search designations")
    @GetMapping("/search")
//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<ApiResponse<DesignationResponse>> search(
            @RequestParam(name = "q", required = false) String searchTerm,
            @PageableDefault(size = 20) Pageable pageable) {
        log.info("Searching designations with term: {}", searchTerm);
        Page<DesignationResponse> page = designationUseCase.search(searchTerm, pageable).map(DesignationMapper::toResponse);
        return new ResponseEntity<>(
                ResponseHandler.success(
                        "Designations retrieved successfully",
                        page.getContent(),
                        page.getNumber(),
                        page.getSize(),
                        page.getTotalElements(),
                        page.getTotalPages()
                ),
                HttpStatus.OK
        );
    }

    @Operation(summary = "Delete designation (soft)")
    @DeleteMapping("/{id}")
//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse<DesignationResponse>> delete(@PathVariable Long id) {
        log.info("Deleting designation with ID: {}", id);
        designationUseCase.softDelete(id);
        return new ResponseEntity<>(
                ResponseHandler.success("Designation deleted successfully"),
                HttpStatus.OK
        );
    }

    @Operation(summary = "Hard delete designation")
    @DeleteMapping("/{id}/hard")
//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse<DesignationResponse>> hardDelete(@PathVariable Long id) {
        log.info("Hard deleting designation with ID: {}", id);
        designationUseCase.hardDelete(id);
        return new ResponseEntity<>(
                ResponseHandler.success("Designation permanently deleted"),
                HttpStatus.OK
        );
    }
}