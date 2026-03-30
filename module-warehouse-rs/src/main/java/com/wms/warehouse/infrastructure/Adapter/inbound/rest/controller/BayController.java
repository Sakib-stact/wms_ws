package com.wms.warehouse.infrastructure.adapter.inbound.rest.controller;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.warehouse.domain.port.inbound.BayUseCase;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.bay.BayCreateRequest;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.bay.BayItem;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.bay.BayResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "Bay", description = "Bay management APIs")
@RestController
@RequestMapping("/api/v1/bay")
@RequiredArgsConstructor
@Slf4j
public class BayController {

    private final BayUseCase bayUseCase;

    @Operation(summary = "Create new Bay", description = "Create a new Bay under a row")
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<List<BayResponse>>> createBay(@Valid @RequestBody List<@Valid BayItem> bays ) {
        try {
            List<BayResponse> response = bayUseCase.create(bays);
            return new ResponseEntity<>(
                    ResponseHandler.success("Bay created successfully", response),
                    HttpStatus.CREATED
            );
        } catch (RuntimeException ex) {
            log.error("Bay creation failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("Bay creation failed", 409, ex),
                    HttpStatus.CONFLICT
            );
        }
    }

}
