package com.wms.warehouse.infrastructure.adapter.outbound.persistence.notification.adapter;

import com.wms.warehouse.application.port.out.NotificationRepoPort;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.notification.entity.NotificationEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.notification.repo.NotificationJpaRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class NotificationPersistenceAdapter implements NotificationRepoPort {

    private final NotificationJpaRepo jpaRepo;

    @Override
    public NotificationEntity save(NotificationEntity entity) {
        return jpaRepo.save(entity);
    }

    @Override
    public Optional<NotificationEntity> findById(Long id) {
        return jpaRepo.findById(id);
    }

    @Override
    public Page<NotificationEntity> findAll(Pageable pageable) {
        return jpaRepo.findAll(pageable);
    }

    @Override
    public Page<NotificationEntity> search(String searchTerm, Pageable pageable) {
        return jpaRepo.search(searchTerm, pageable);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepo.deleteById(id);
    }
}