package com.wms.setup.application.service;

import com.wms.setup.application.port.in.AppUseCase;
import com.wms.setup.application.port.out.AppRepoPort;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.app.AppCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.app.AppResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.app.AppUpdateRequest;
import com.wms.setup.infrastructure.adapter.outbound.persistence.app.entity.AppEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class AppService implements AppUseCase {

    private final AppRepoPort appPort;

    @Override
    @Transactional
    public AppResponse create(AppCreateRequest request) {
        log.info("Creating app with code: {}", request.getAppCode());

        // Validate unique app code
        if (appPort.existsByAppCode(request.getAppCode())) {
            throw new IllegalArgumentException("App with code '" + request.getAppCode() + "' already exists");
        }

        // Build entity
        AppEntity app = AppEntity.builder()
                .appCode(request.getAppCode())
                .appLabel(request.getAppLabel())
                .appType(request.getAppType())
                .targetedPlatform(request.getTargetedPlatform())
                .versionCode(request.getVersionCode())
                .versionSlNo(request.getVersionSlNo())
                .lastUpdateType(request.getLastUpdateType())
                .build();

        // Save
        AppEntity saved = appPort.save(app);

        log.info("App created successfully with ID: {}", saved.getAppId());
        return toResponse(saved);
    }

    @Override
    @Transactional
    public AppResponse update(Long appId, AppUpdateRequest request) {
        log.info("Updating app with ID: {}", appId);

        // Find existing
        AppEntity existing = appPort.findById(appId)
                .orElseThrow(() -> new IllegalArgumentException("App not found with ID: " + appId));

        // Update fields (only non-null values)
        if (request.getAppLabel() != null) {
            existing.setAppLabel(request.getAppLabel());
        }
        if (request.getAppType() != null) {
            existing.setAppType(request.getAppType());
        }
        if (request.getTargetedPlatform() != null) {
            existing.setTargetedPlatform(request.getTargetedPlatform());
        }
        if (request.getVersionCode() != null) {
            existing.setVersionCode(request.getVersionCode());
        }
        if (request.getVersionSlNo() != null) {
            existing.setVersionSlNo(request.getVersionSlNo());
        }

        if (request.getLastUpdateType() != null) {
            existing.setLastUpdateType(request.getLastUpdateType());
        }

        // Save
        AppEntity updated = appPort.save(existing);

        log.info("App updated successfully with ID: {}", appId);
        return toResponse(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public AppResponse getById(Long appId) {
        log.info("Fetching app with ID: {}", appId);

        AppEntity app = appPort.findById(appId)
                .orElseThrow(() -> new IllegalArgumentException("App not found with ID: " + appId));

        return toResponse(app);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AppResponse> getAll(Pageable pageable) {
        log.info("Fetching all apps with page: {}, size: {}", pageable.getPageNumber(), pageable.getPageSize());

        return appPort.findAll(pageable)
                .map(this::toResponse);
    }

    @Override
    @Transactional
    public void softDelete(Long appId) {
        log.info("Deleting app with ID: {}", appId);

        if (!appPort.findById(appId).isPresent()) {
            throw new IllegalArgumentException("App not found with ID: " + appId);
        }

        appPort.deleteById(appId);
        log.info("App deleted successfully with ID: {}", appId);
    }

    // =========== Mapper ===========

    private AppResponse toResponse(AppEntity app) {
        return AppResponse.builder()
                .appId(app.getAppId())
                .appCode(app.getAppCode())
                .appLabel(app.getAppLabel())
                .appType(app.getAppType())
                .targetedPlatform(app.getTargetedPlatform())
                .versionCode(app.getVersionCode())
                .versionSlNo(app.getVersionSlNo())
                .lastUpdateType(app.getLastUpdateType())
                .build();
    }
}