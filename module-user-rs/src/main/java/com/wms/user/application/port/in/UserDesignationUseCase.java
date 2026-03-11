package com.wms.user.application.port.in;

import com.wms.user.infrastructure.adapter.inbound.rest.dto.userdesignation.UserDesignationAssignRequest;
import com.wms.user.infrastructure.adapter.outbound.persistence.designation.entity.UserDesignationEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserDesignationUseCase {
    UserDesignationEntity assign(UserDesignationAssignRequest request);
    Page<UserDesignationEntity> getByUserId(Long userId, Pageable pageable);
    Page<UserDesignationEntity> getByDesignationId(Long designationId, Pageable pageable);
    void revoke(Long userDesigId);
    void revokeByUserAndDesignation(Long userId, Long designationId);
}