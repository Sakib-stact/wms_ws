package com.wms.user.infrastructure.adapter.outbound.persistence.department.repo;

import com.wms.user.infrastructure.adapter.outbound.persistence.department.entity.UserDepartmentEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserDepartmentJpaRepository extends JpaRepository<UserDepartmentEntity, Long> {
    boolean existsByUser_UserIdAndDepartment_DeptId(Long userId, Integer deptId);
    Page<UserDepartmentEntity> findByUser_UserId(Long userId, Pageable pageable);
    Page<UserDepartmentEntity> findByDepartment_DeptId(Integer deptId, Pageable pageable);
    void deleteByUser_UserIdAndDepartment_DeptId(Long userId, Integer deptId);
}