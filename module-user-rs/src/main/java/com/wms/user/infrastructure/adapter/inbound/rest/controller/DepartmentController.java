package com.wms.user.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.department.DepartmentCreateRequest;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.department.DepartmentResponse;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.department.DepartmentUpdateRequest;
import com.wms.user.infrastructure.adapter.inbound.rest.mapper.DepartmentMapper;
import com.wms.user.application.service.DepartmentService;
import com.wms.user.infrastructure.adapter.outbound.persistence.department.entity.DepartmentEntity;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Department", description = "Department management APIs")
@RestController
@RequestMapping("/api/v1/departments")
public class DepartmentController {

    private final DepartmentService service;

    public DepartmentController(DepartmentService service) {
        this.service = service;
    }

    //@PreAuthorize("true")
    @GetMapping("/test-sec")
    public ApiResponse<String> test() {
        return ResponseHandler.success("Success", "Ok");
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<DepartmentResponse>> create(@Valid @RequestBody DepartmentCreateRequest req) {
        try {
            DepartmentEntity department = service.create(req);
            return new ResponseEntity<>(ResponseHandler.success("Department creation successful", DepartmentMapper.toResponse(department) ), HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(ResponseHandler.error("Department creation failed", 409, e), HttpStatus.CONFLICT);
        }
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<DepartmentResponse>> update(@PathVariable Long id, @Valid @RequestBody DepartmentUpdateRequest req) {
        try {
            DepartmentEntity department = service.updatePartial(id, req);
            return new ResponseEntity<>(ResponseHandler.success("Department creation successful", DepartmentMapper.toResponse(department) ), HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(ResponseHandler.error("Department creation failed", 409, e), HttpStatus.CONFLICT);
        }
    }

    @GetMapping("/{id}")
    @PreAuthorize("@featurePermissionEvaluator.hasFeature(authentication, 'VIEW_DEPT')")
    public ResponseEntity<ApiResponse<DepartmentResponse>> getById(@PathVariable Long id) {
        return new ResponseEntity<>(ResponseHandler.success("Successfully fetch department", DepartmentMapper.toResponse(service.getById(id)) ), HttpStatus.OK);
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<DepartmentResponse>> list(@ParameterObject @PageableDefault(size = 20) Pageable pageable) {
        Page<DepartmentResponse> page = service.list(pageable).map(DepartmentMapper::toResponse);
        return new ResponseEntity<>(ResponseHandler.success("Successfully fetch department", page.getContent(), page.getNumber(), page.getSize(), page.getTotalElements(), page.getTotalPages()), HttpStatus.OK);
    }

    @GetMapping("/search")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<DepartmentResponse>> search(
            @RequestHeader(name = "tz", required = false) String tz,
            @RequestParam(name = "q", required = false) String q,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable
    ) {
        Page<DepartmentResponse> page = service.search(q, pageable).map(DepartmentMapper::toResponse);
        return new ResponseEntity<>(ResponseHandler.success("Successfully fetch department", page.getContent(), page.getNumber(), page.getSize(), page.getTotalElements(), page.getTotalPages()), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse<DepartmentResponse>> delete(@PathVariable Long id) {
        service.softDelete(id);
        return new ResponseEntity<>(ResponseHandler.success("Successfully deleted"), HttpStatus.OK);
    }
}


