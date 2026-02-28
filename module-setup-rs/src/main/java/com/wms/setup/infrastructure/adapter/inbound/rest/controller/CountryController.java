package com.wms.setup.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.setup.application.port.in.CountryUseCase;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.country.CountryCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.country.CountryResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.country.CountryUpdateRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.web.PageableDefault;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Country", description = "Country management APIs")
@RestController
@RequestMapping("/api/v1/countries")
@RequiredArgsConstructor
@Slf4j
public class CountryController {

    private final CountryUseCase countryUseCase;

//    @Operation(
//            summary = "Create new country",
//            description = "Create a new country configuration"
//    )
//    @PostMapping
//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
//    public ResponseEntity<ApiResponse<CountryResponse>> create(
//            @Valid @RequestBody CountryCreateRequest request) {
//
//        try {
//            log.info("Creating new country with ISO: {}", request.getIso());
//
//            CountryResponse response = countryUseCase.create(request);
//            return new ResponseEntity<>(
//                    ResponseHandler.success("Country created successfully", response),
//                    HttpStatus.CREATED
//            );
//        } catch (RuntimeException ex) {
//            log.error("Country creation failed: {}", ex.getMessage());
//
//            return new ResponseEntity<>(
//                    ResponseHandler.error("Country creation failed", 409, ex),
//                    HttpStatus.CONFLICT
//            );
//        }
//    }

//    @Operation(
//            summary = "Update country",
//            description = "Partially update existing country"
//    )
//    @PatchMapping("/{id}")
//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
//    public ResponseEntity<ApiResponse<CountryResponse>> update(
//            @PathVariable Integer id,
//            @Valid @RequestBody CountryUpdateRequest request) {
//
//        try {
//            log.info("Updating country with ID: {}", id);
//            CountryResponse response = countryUseCase.update(id, request);
//            return ResponseEntity.ok(
//                    ResponseHandler.success("Country updated successfully", response)
//            );
//        } catch (RuntimeException ex) {
//            log.error("Country update failed: {}", ex.getMessage());
//            return new ResponseEntity<>(
//                    ResponseHandler.error("Country update failed", 409, ex),
//                    HttpStatus.CONFLICT
//            );
//        }
//    }

    @Operation(
            summary = "Get country by ID",
            description = "Fetch country details by ID"
    )
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<CountryResponse>> getById(@PathVariable Integer id) {

        try {
            log.info("Fetching country with ID: {}", id);
            CountryResponse response = countryUseCase.getById(id);
            return ResponseEntity.ok(
                    ResponseHandler.success("Country fetched successfully", response)
            );
        } catch (RuntimeException ex) {
            log.error("Fetching country failed: {}", ex.getMessage());

            return new ResponseEntity<>(
                    ResponseHandler.error("Country not found", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @Operation(
            summary = "Get all countries",
            description = "Fetch all countries with pagination"
    )
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Page<CountryResponse>>> getAll(
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {

        log.info("Fetching all countries");

        Page<CountryResponse> response = countryUseCase.getAll(pageable);
        return ResponseEntity.ok(
                ResponseHandler.success("Countries fetched successfully", response)
        );
    }

    @Operation(
            summary = "Delete country",
            description = "Delete country by ID"
    )
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer id) {

        try {
            log.info("Deleting country with ID: {}", id);
            countryUseCase.softDelete(id);
            return ResponseEntity.ok(
                    ResponseHandler.success("Country deleted successfully", null)
            );
        } catch (RuntimeException ex) {
            log.error("Country deletion failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Country deletion failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }
}