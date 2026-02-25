package com.wms.user.application.service;

import com.wms.commons.exception.ActionFailedException;
import com.wms.commons.exception.NotFoundException;
import com.wms.commons.exception.ValidationFailedException;
import com.wms.user.application.port.in.UserDepartmentUseCase;
import com.wms.user.application.port.out.DepartmentRepositoryPort;
import com.wms.user.application.port.out.UserDepartmentRepositoryPort;
import com.wms.user.application.port.out.UserRepositoryPort;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.userdepartment.UserDepartmentAssignRequest;
import com.wms.user.infrastructure.adapter.outbound.persistence.department.entity.DepartmentEntity;
import com.wms.user.infrastructure.adapter.outbound.persistence.department.entity.UserDepartmentEntity;
import com.wms.user.infrastructure.adapter.outbound.persistence.user.entity.UserEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserDepartmentService implements UserDepartmentUseCase {

    private final UserDepartmentRepositoryPort repo;
    private final UserRepositoryPort           userRepo;
    private final DepartmentRepositoryPort     deptRepo;

    @Override
    @Transactional
    public UserDepartmentEntity assign(UserDepartmentAssignRequest request) {
        log.info("Assigning user {} to department {}", request.getUserId(), request.getDeptId());

        UserEntity user = userRepo.findById(request.getUserId())
                .orElseThrow(() -> new NotFoundException("User not found: " + request.getUserId()));

        DepartmentEntity department = deptRepo.findById(Long.valueOf(request.getDeptId()))
                .orElseThrow(() -> new NotFoundException("Department not found: " + request.getDeptId()));

        if (repo.existsByUserIdAndDeptId(request.getUserId(), request.getDeptId())) {
            throw new ValidationFailedException("User is already assigned to this department");
        }

        UserDepartmentEntity entity = new UserDepartmentEntity();
        entity.setUser(user);
        entity.setDepartment(department);

        UserDepartmentEntity saved = repo.save(entity);
        log.info("User {} assigned to department {} successfully", request.getUserId(), request.getDeptId());
        return saved;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UserDepartmentEntity> getByUserId(Long userId, Pageable pageable) {
        return repo.findByUserId(userId, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UserDepartmentEntity> getByDeptId(Integer deptId, Pageable pageable) {
        return repo.findByDeptId(deptId, pageable);
    }

    @Override
    @Transactional
    public void revoke(Long userDeptId) {
        UserDepartmentEntity entity = repo.findById(userDeptId)
                .orElseThrow(() -> new NotFoundException("Assignment not found: " + userDeptId));
        try {
            repo.delete(entity);
            log.info("UserDepartment revoked: {}", userDeptId);
        } catch (Exception ex) {
            throw new ActionFailedException("Failed to revoke department assignment");
        }
    }

    @Override
    @Transactional
    public void revokeByUserAndDept(Long userId, Integer deptId) {
        if (!repo.existsByUserIdAndDeptId(userId, deptId)) {
            throw new NotFoundException("Assignment not found for user " + userId + " and dept " + deptId);
        }
        try {
            repo.deleteByUserIdAndDeptId(userId, deptId);
            log.info("UserDepartment revoked for user {} dept {}", userId, deptId);
        } catch (Exception ex) {
            throw new ActionFailedException("Failed to revoke department assignment");
        }
    }
}