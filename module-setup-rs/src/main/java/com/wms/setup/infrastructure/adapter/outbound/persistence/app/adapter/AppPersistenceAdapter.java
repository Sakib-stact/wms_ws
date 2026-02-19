package com.wms.setup.infrastructure.adapter.outbound.persistence.app.adapter;


import com.wms.setup.application.port.out.AppRepoPort;
import com.wms.setup.infrastructure.adapter.outbound.persistence.app.entity.AppEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.app.repo.AppJpaRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class AppPersistenceAdapter implements AppRepoPort {

    private final AppJpaRepo appRepository;

    @Override
    public AppEntity save(AppEntity app) {
        AppEntity entity = toEntity(app);
        AppEntity saved = appRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<AppEntity> findById(Long appId) {
        return appRepository.findById(appId)
                .map(this::toDomain);
    }

    @Override
    public Page<AppEntity> findAll(Pageable pageable) {
        return appRepository.findAll(pageable)
                .map(this::toDomain);
    }

    @Override
    public void deleteById(Long appId) {
        appRepository.deleteById(appId);
    }

    @Override
    public boolean existsByAppCode(String appCode) {
        return appRepository.existsByAppCode(appCode);
    }

    // =========== Mappers ===========

    private AppEntity toEntity(AppEntity app) {
        AppEntity entity = new AppEntity();
        entity.setAppId(app.getAppId());
        entity.setAppCode(app.getAppCode());
        entity.setAppLabel(app.getAppLabel());
        entity.setAppType(app.getAppType());
        entity.setTargetedPlatform(app.getTargetedPlatform());
        entity.setVersionCode(app.getVersionCode());
        entity.setVersionSlNo(app.getVersionSlNo());
        entity.setLastUpdateType(app.getLastUpdateType());
        return entity;
    }

    private AppEntity toDomain(AppEntity entity) {
        return AppEntity.builder()
                .appId(entity.getAppId())
                .appCode(entity.getAppCode())
                .appLabel(entity.getAppLabel())
                .appType(entity.getAppType())
                .targetedPlatform(entity.getTargetedPlatform())
                .versionCode(entity.getVersionCode())
                .versionSlNo(entity.getVersionSlNo())
                .lastUpdateType(entity.getLastUpdateType())
                .build();
    }
}