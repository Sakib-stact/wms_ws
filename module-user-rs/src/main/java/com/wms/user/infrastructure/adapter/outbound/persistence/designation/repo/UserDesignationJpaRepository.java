package com.wms.user.infrastructure.adapter.outbound.persistence.designation.repo;

import com.wms.user.infrastructure.adapter.outbound.persistence.designation.entity.UserDesignationEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserDesignationJpaRepository extends JpaRepository<UserDesignationEntity, Long> {
    boolean existsByUser_UserIdAndDesignation_DesignationId(Long userId, Long designationId);
    Page<UserDesignationEntity> findByUser_UserId(Long userId, Pageable pageable);
    Page<UserDesignationEntity> findByDesignation_DesignationId(Long designationId, Pageable pageable);
    void deleteByUser_UserIdAndDesignation_DesignationId(Long userId, Long designationId);
}