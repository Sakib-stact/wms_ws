package com.wms.setup.application.service;

import com.wms.setup.application.port.in.AppUseCase;
import com.wms.setup.application.port.out.AppRepoPort;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.app.AppCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.app.AppResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.app.AppUpdateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.mapper.AppMapper;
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
    private  final AppMapper appMapper;

    @Override
    @Transactional
    public AppResponse create(AppCreateRequest request) {
        log.info("Creating app with code: {}",request.appCode());

        // Validate unique app code
        if (appPort.existsByAppCode(request.appCode())) {
            throw new IllegalArgumentException("App with code '" + request.appCode() + "' already exists");
        }

        // Build entity
        AppEntity app = appMapper.toEntity(request);

        // Save
        AppEntity saved = appPort.save(app);

        log.info("App created successfully with ID: {}", saved.getAppId());
        return appMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public AppResponse update(Long appId, AppUpdateRequest request) {
        log.info("Updating app with ID: {}", appId);

        // Find existing
        AppEntity existing = appPort.findById(appId)
                .orElseThrow(() -> new IllegalArgumentException("App not found with ID: " + appId));

        // Update fields (only non-null values)
        if (request.appLabel() != null) {
            existing.setAppLabel(request.appLabel());
        }
        if (request.appType() != null) {
            existing.setAppType(request.appType());
        }
        if (request.targetedPlatform() != null) {
            existing.setTargetedPlatform(request.targetedPlatform());
        }
        if (request.versionCode() != null) {
            existing.setVersionCode(request.versionCode());
        }
        if (request.versionSlNo() != null) {
            existing.setVersionSlNo(request.versionSlNo());
        }

        if (request.lastUpdateType() != null) {
            existing.setLastUpdateType(request.lastUpdateType());
        }

        // Save
        AppEntity updated = appPort.save(existing);

        log.info("App updated successfully with ID: {}", appId);
        return appMapper.toResponse(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public AppResponse getById(Long appId) {
        log.info("Fetching app with ID: {}", appId);

        AppEntity app = appPort.findById(appId)
                .orElseThrow(() -> new IllegalArgumentException("App not found with ID: " + appId));

        return appMapper.toResponse(app);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AppResponse> getAll(Pageable pageable) {
        log.info("Fetching all apps with page: {}, size: {}", pageable.getPageNumber(), pageable.getPageSize());

        return appPort.findAll(pageable).map(appMapper::toResponse);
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

}