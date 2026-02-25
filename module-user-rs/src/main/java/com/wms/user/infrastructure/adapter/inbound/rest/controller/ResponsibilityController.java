package com.wms.user.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.user.application.port.in.ResponsibilityUseCase;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.responsibility.ResponsibilityCreateRequest;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.responsibility.ResponsibilityResponse;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.responsibility.ResponsibilityUpdateRequest;
import com.wms.user.infrastructure.adapter.inbound.rest.mapper.ResponsibilityMapper;
import com.wms.user.infrastructure.adapter.outbound.persistence.responsibility.entity.ResponsibilityEntity;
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

@Tag(name = "Responsibility", description = "Responsibility management APIs")
@RestController
@RequestMapping("/api/v1/responsibilities")
@RequiredArgsConstructor
@Slf4j
public class ResponsibilityController {

    private final ResponsibilityUseCase useCase;
    private final ResponsibilityMapper responsibilityMapper;

    @Operation(summary = "Create a new responsibility")
    @PostMapping
    public ResponseEntity<ApiResponse<ResponsibilityResponse>> create(
            @Valid @RequestBody ResponsibilityCreateRequest request) {
        try {
            ResponsibilityEntity entity = useCase.create(request);
            return new ResponseEntity<>(
                    ResponseHandler.success("Responsibility created successfully", responsibilityMapper.toResponse(entity)),
                    HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(
                    ResponseHandler.error("Responsibility creation failed", 409, e),
                    HttpStatus.CONFLICT);
        }
    }

    @Operation(summary = "Update responsibility (partial)")
    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<ResponsibilityResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody ResponsibilityUpdateRequest request) {
        try {
            ResponsibilityEntity entity = useCase.updatePartial(id, request);
            return new ResponseEntity<>(
                    ResponseHandler.success("Responsibility updated successfully", responsibilityMapper.toResponse(entity)),
                    HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(
                    ResponseHandler.error("Responsibility update failed", 409, e),
                    HttpStatus.CONFLICT);
        }
    }

    @Operation(summary = "Get responsibility by ID")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ResponsibilityResponse>> getById(@PathVariable Long id) {
        ResponsibilityEntity entity = useCase.getById(id);
        return new ResponseEntity<>(
                ResponseHandler.success("Responsibility retrieved successfully", responsibilityMapper.toResponse(entity)),
                HttpStatus.OK);
    }

    @Operation(summary = "List all responsibilities")
    @GetMapping
    public ResponseEntity<ApiResponse<ResponsibilityResponse>> list(
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {
        Page<ResponsibilityResponse> page = useCase.list(pageable).map(responsibilityMapper::toResponse);
        return new ResponseEntity<>(
                ResponseHandler.success("Responsibilities retrieved successfully",
                        page.getContent(), page.getNumber(), page.getSize(),
                        page.getTotalElements(), page.getTotalPages()),
                HttpStatus.OK);
    }

    @Operation(summary = "List responsibilities by designation")
    @GetMapping("/by-designation/{designationId}")
    public ResponseEntity<ApiResponse<ResponsibilityResponse>> listByDesignation(
            @PathVariable Long designationId,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {
        Page<ResponsibilityResponse> page = useCase.listByDesignation(designationId, pageable)
                .map(responsibilityMapper::toResponse);
        return new ResponseEntity<>(
                ResponseHandler.success("Responsibilities retrieved successfully",
                        page.getContent(), page.getNumber(), page.getSize(),
                        page.getTotalElements(), page.getTotalPages()),
                HttpStatus.OK);
    }

    @Operation(summary = "Search responsibilities")
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<ResponsibilityResponse>> search(
            @RequestParam(name = "q", required = false) String searchTerm,
            @PageableDefault(size = 20) Pageable pageable) {
        Page<ResponsibilityResponse> page = useCase.search(searchTerm, pageable).map(responsibilityMapper::toResponse);
        return new ResponseEntity<>(
                ResponseHandler.success("Responsibilities retrieved successfully",
                        page.getContent(), page.getNumber(), page.getSize(),
                        page.getTotalElements(), page.getTotalPages()),
                HttpStatus.OK);
    }

    @Operation(summary = "Soft delete responsibility")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        useCase.softDelete(id);
        return new ResponseEntity<>(
                ResponseHandler.success("Responsibility deleted successfully"),
                HttpStatus.OK);
    }

    @Operation(summary = "Hard delete responsibility")
    @DeleteMapping("/{id}/hard")
    public ResponseEntity<ApiResponse<Void>> hardDelete(@PathVariable Long id) {
        useCase.hardDelete(id);
        return new ResponseEntity<>(
                ResponseHandler.success("Responsibility permanently deleted"),
                HttpStatus.OK);
    }
}