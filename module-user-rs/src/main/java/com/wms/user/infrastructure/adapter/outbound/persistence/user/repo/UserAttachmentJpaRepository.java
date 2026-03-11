package com.wms.user.infrastructure.adapter.outbound.persistence.user.repo;

import com.wms.user.infrastructure.adapter.outbound.persistence.user.entity.UserAttachmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserAttachmentJpaRepository extends JpaRepository<UserAttachmentEntity, Long> {
    List<UserAttachmentEntity> findByUser_UserId(Long userId);
}