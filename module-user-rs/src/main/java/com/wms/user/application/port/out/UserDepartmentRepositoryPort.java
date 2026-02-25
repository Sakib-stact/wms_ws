package com.wms.user.application.port.out;

import com.wms.user.infrastructure.adapter.outbound.persistence.department.entity.UserDepartmentEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

public interface UserDepartmentRepositoryPort {
    UserDepartmentEntity save(UserDepartmentEntity entity);
    Optional<UserDepartmentEntity> findById(Long id);
    boolean existsById(Long id);
    boolean existsByUserIdAndDeptId(Long userId, Integer deptId);
    Page<UserDepartmentEntity> findByUserId(Long userId, Pageable pageable);
    Page<UserDepartmentEntity> findByDeptId(Integer deptId, Pageable pageable);
    void delete(UserDepartmentEntity entity);
    void deleteById(Long id);
    void deleteByUserIdAndDeptId(Long userId, Integer deptId);
}