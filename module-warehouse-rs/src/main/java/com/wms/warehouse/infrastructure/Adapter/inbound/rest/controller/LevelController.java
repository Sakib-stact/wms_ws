package com.wms.warehouse.infrastructure.adapter.inbound.rest.controller;


import com.wms.commons.dto.ApiResponse;
import com.wms.commons.utils.ResponseHandler;
import com.wms.warehouse.domain.port.inbound.LevelUseCase;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.bay.BayResponse;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.level.LevelResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Level", description = "Level management APIs")
@RestController
@RequestMapping("/api/v1/level")
@RequiredArgsConstructor
@Slf4j
public class LevelController {
    private final LevelUseCase levelUseCase;

    @Operation(summary = "Get all Levels", description = "Retrieve all levels with pagination")
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<LevelResponse>> getAll(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @ParameterObject @PageableDefault(size = 20,sort = "createdAt",direction = Sort.Direction.DESC) Pageable pageable) {
        log.info("Fetching all levels - page: {}, size: {}", pageable.getPageNumber(), pageable.getPageSize());

        Page<LevelResponse> response = levelUseCase.getAll(pageable);
        return new ResponseEntity<>(
                ResponseHandler.success("Levels fetched successfully", response.getContent(),response.getNumber(),response.getSize(),response.getTotalElements(),response.getTotalPages()), HttpStatus.OK);

    }

    @Operation(summary = "Get levels by bayId", description = "Retrieve all levels under a specific bay")
    @GetMapping("/levels/{bayId}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<LevelResponse>> getAllByBayId(
            @PathVariable long bayId,
            @ParameterObject @PageableDefault(size = 20,sort = "createdAt",direction = Sort.Direction.DESC) Pageable pageable) {
        log.info("Fetching levels for bay ID: {}", bayId);

        Page<LevelResponse> response = levelUseCase.getAllByBayId(bayId, pageable);
        return new ResponseEntity<>(
                ResponseHandler.success("Levels fetched successfully", response.getContent(),response.getNumber(),response.getSize(),response.getTotalElements(),response.getTotalPages()),HttpStatus.OK);
    }

    @Operation(summary = "Get level by ID", description = "Retrieve a level by its ID")
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
    public ResponseEntity<ApiResponse<LevelResponse>> getById(
            @Parameter(
                    description = "Timezone in IANA format",
                    example = "Asia/Dhaka",
                    required = true,
                    schema = @Schema(defaultValue = "Asia/Dhaka")
            )
            @RequestHeader(name = "tz", required = true) String timezone,
            @PathVariable Long id) {
        try {
            log.info("Fetching level with ID: {}", id);

            LevelResponse response = levelUseCase.getById(id);
            return ResponseEntity.ok(
                    ResponseHandler.success("Level fetched successfully", response)
            );
        } catch (RuntimeException ex) {
            log.error("Fetching level failed: {}", ex.getMessage());
            return new ResponseEntity<>(
                    ResponseHandler.error("level not found", 404, ex),
                    HttpStatus.NOT_FOUND
            );
        }
    }

}
