package com.wms.user.application.port.out;

import com.wms.user.infrastructure.adapter.outbound.persistence.designation.entity.UserDesignationEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

public interface UserDesignationRepositoryPort {
    UserDesignationEntity save(UserDesignationEntity entity);
    Optional<UserDesignationEntity> findById(Long id);
    boolean existsById(Long id);
    boolean existsByUserIdAndDesignationId(Long userId, Long designationId);
    Page<UserDesignationEntity> findByUserId(Long userId, Pageable pageable);
    Page<UserDesignationEntity> findByDesignationId(Long designationId, Pageable pageable);
    void delete(UserDesignationEntity entity);
    void deleteById(Long id);
    void deleteByUserIdAndDesignationId(Long userId, Long designationId);
}