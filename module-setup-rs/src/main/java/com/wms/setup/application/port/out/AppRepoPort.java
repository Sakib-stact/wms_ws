package com.wms.setup.application.port.out;

import com.wms.setup.infrastructure.adapter.outbound.persistence.app.entity.AppEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface AppRepoPort {

    AppEntity save(AppEntity app);

    Optional<AppEntity> findById(Long appId);

    Page<AppEntity> findAll(Pageable pageable);

    void deleteById(Long appId);

    boolean existsByAppCode(String appCode);
}
