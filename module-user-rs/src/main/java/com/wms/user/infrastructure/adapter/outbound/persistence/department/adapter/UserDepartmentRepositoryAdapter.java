package com.wms.user.infrastructure.adapter.outbound.persistence.department.adapter;

import com.wms.user.application.port.out.UserDepartmentRepositoryPort;
import com.wms.user.infrastructure.adapter.outbound.persistence.department.entity.UserDepartmentEntity;
import com.wms.user.infrastructure.adapter.outbound.persistence.department.repo.UserDepartmentJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserDepartmentRepositoryAdapter implements UserDepartmentRepositoryPort {

    private final UserDepartmentJpaRepository repo;

    @Override public UserDepartmentEntity save(UserDepartmentEntity e)       { return repo.save(e); }
    @Override public Optional<UserDepartmentEntity> findById(Long id)         { return repo.findById(id); }
    @Override public boolean existsById(Long id)                              { return repo.existsById(id); }
    @Override public void delete(UserDepartmentEntity e)                      { repo.delete(e); }
    @Override public void deleteById(Long id)                                 { repo.deleteById(id); }
    @Override public Page<UserDepartmentEntity> findByUserId(Long userId, Pageable p) {
        return repo.findByUser_UserId(userId, p);
    }
    @Override public Page<UserDepartmentEntity> findByDeptId(Integer deptId, Pageable p) {
        return repo.findByDepartment_DeptId(deptId, p);
    }
    @Override public boolean existsByUserIdAndDeptId(Long userId, Integer deptId) {
        return repo.existsByUser_UserIdAndDepartment_DeptId(userId, deptId);
    }
    @Override @Transactional
    public void deleteByUserIdAndDeptId(Long userId, Integer deptId) {
        repo.deleteByUser_UserIdAndDepartment_DeptId(userId, deptId);
    }
}