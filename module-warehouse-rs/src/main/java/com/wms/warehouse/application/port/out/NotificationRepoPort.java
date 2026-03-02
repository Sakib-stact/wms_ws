package com.wms.warehouse.application.port.out;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.notification.entity.NotificationEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface NotificationRepoPort {

    NotificationEntity save(NotificationEntity entity);

    Optional<NotificationEntity> findById(Long notificationId);

    Page<NotificationEntity> findAll(Pageable pageable);

    Page<NotificationEntity> search(String searchTerm, Pageable pageable);

    void deleteById(Long notificationId);
}