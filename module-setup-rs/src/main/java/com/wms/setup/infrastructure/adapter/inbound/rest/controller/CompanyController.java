package com.wms.setup.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.setup.application.port.in.CompanyUseCase;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.company.CompanyCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.company.CompanyResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.company.CompanyUpdateRequest;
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

@Tag(name = "Company", description = "Company management APIs")
@RestController
@RequestMapping("/api/v1/companies")
@RequiredArgsConstructor
@Slf4j
public class CompanyController {

    private final CompanyUseCase companyService;

    // ================= CREATE =================
    @Operation(summary = "Create new company", description = "Create a new company")
    @PostMapping
    public ResponseEntity<ApiResponse<CompanyResponse>> create(@Valid @RequestBody CompanyCreateRequest request) {

        try {
            log.info("Creating new company with name: {}", request.getCompanyName());

            CompanyResponse response = companyService.create(request);
            return new ResponseEntity<>(
                    ResponseHandler.success("Company created successfully", response),
                    HttpStatus.CREATED
            );

        } catch (RuntimeException ex) {
            log.error("Company creation failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Company creation failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    // ================= UPDATE =================
    @Operation(summary = "Update company", description = "Update existing company")
    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<CompanyResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody CompanyUpdateRequest request) {

        try {
            log.info("Partially updating company with ID: {}", id);

            CompanyResponse response = companyService.update(id,request);
            return new ResponseEntity<>(
                    ResponseHandler.success("Company updated successfully", response),HttpStatus.OK
            );

        } catch (RuntimeException ex) {
            log.error("Company patch update failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Company update failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

    // ================= GET BY ID =================
    @Operation(summary = "Get company by ID", description = "Fetch company details by ID")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CompanyResponse>> getById(@PathVariable Long id) {

        try {
            log.info("Fetching company with ID: {}", id);

            CompanyResponse response = companyService.getById(id);
            return ResponseEntity.ok(
                    ResponseHandler.success("Company fetched successfully", response)
            );

        } catch (RuntimeException ex) {
            log.error("Fetching company failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Company not found", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    // ================= GET ALL =================
    @Operation(summary = "Get all companies", description = "Fetch all companies with pagination")
    @GetMapping
    public ResponseEntity<ApiResponse<Page<CompanyResponse>>> getAll(@ParameterObject @PageableDefault(size = 20) Pageable pageable) {

        log.info("Fetching all companies");

        Page<CompanyResponse> response = companyService.getAll(pageable);
        return ResponseEntity.ok(
                ResponseHandler.success("Companies fetched successfully", response)
        );
    }

    // ================= SEARCH =================
    @Operation(summary = "Search companies", description = "Search companies by keyword")
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<Page<CompanyResponse>>> search(
            @RequestParam String searchTerm,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {

        log.info("Searching companies with keyword: {}", searchTerm);

        Page<CompanyResponse> response = companyService.search(searchTerm, pageable);
        return ResponseEntity.ok(
                ResponseHandler.success("Search completed successfully", response)
        );
    }

    // ================= SOFT DELETE =================
    @Operation(summary = "Soft delete company", description = "Soft delete company by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {

        try {
            log.info("Soft deleting company with ID: {}", id);

            companyService.softDelete(id);
            return ResponseEntity.ok(
                    ResponseHandler.success("Company deleted successfully", null)
            );

        } catch (RuntimeException ex) {
            log.error("Company deletion failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Company deletion failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }


}

