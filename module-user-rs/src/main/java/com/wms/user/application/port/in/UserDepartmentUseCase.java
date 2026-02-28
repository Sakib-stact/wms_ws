package com.wms.user.application.port.in;

import com.wms.user.infrastructure.adapter.inbound.rest.dto.userdepartment.UserDepartmentAssignRequest;
import com.wms.user.infrastructure.adapter.outbound.persistence.department.entity.UserDepartmentEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserDepartmentUseCase {
    UserDepartmentEntity assign(UserDepartmentAssignRequest request);
    Page<UserDepartmentEntity> getByUserId(Long userId, Pageable pageable);
    Page<UserDepartmentEntity> getByDeptId(Integer deptId, Pageable pageable);
    void revoke(Long userDeptId);
    void revokeByUserAndDept(Long userId, Integer deptId);
}