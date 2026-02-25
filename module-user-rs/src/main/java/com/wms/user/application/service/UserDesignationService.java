package com.wms.user.application.service;

import com.wms.commons.exception.ActionFailedException;
import com.wms.commons.exception.NotFoundException;
import com.wms.commons.exception.ValidationFailedException;
import com.wms.user.application.port.in.UserDesignationUseCase;
import com.wms.user.application.port.out.DesignationRepositoryPort;
import com.wms.user.application.port.out.UserDesignationRepositoryPort;
import com.wms.user.application.port.out.UserRepositoryPort;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.userdesignation.UserDesignationAssignRequest;
import com.wms.user.infrastructure.adapter.outbound.persistence.designation.entity.DesignationEntity;
import com.wms.user.infrastructure.adapter.outbound.persistence.designation.entity.UserDesignationEntity;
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
public class UserDesignationService implements UserDesignationUseCase {

    private final UserDesignationRepositoryPort repo;
    private final UserRepositoryPort            userRepo;
    private final DesignationRepositoryPort     desigRepo;

    @Override
    @Transactional
    public UserDesignationEntity assign(UserDesignationAssignRequest request) {
        log.info("Assigning user {} to designation {}", request.getUserId(), request.getDesigId());

        UserEntity user = userRepo.findById(request.getUserId())
                .orElseThrow(() -> new NotFoundException("User not found: " + request.getUserId()));

        DesignationEntity designation = desigRepo.findById(request.getDesigId())
                .orElseThrow(() -> new NotFoundException("Designation not found: " + request.getDesigId()));

        if (repo.existsByUserIdAndDesignationId(request.getUserId(), request.getDesigId())) {
            throw new ValidationFailedException("User is already assigned to this designation");
        }

        UserDesignationEntity entity = new UserDesignationEntity();
        entity.setUser(user);
        entity.setDesignation(designation);

        UserDesignationEntity saved = repo.save(entity);
        log.info("User {} assigned to designation {} successfully", request.getUserId(), request.getDesigId());
        return saved;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UserDesignationEntity> getByUserId(Long userId, Pageable pageable) {
        return repo.findByUserId(userId, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UserDesignationEntity> getByDesignationId(Long designationId, Pageable pageable) {
        return repo.findByDesignationId(designationId, pageable);
    }

    @Override
    @Transactional
    public void revoke(Long userDesigId) {
        UserDesignationEntity entity = repo.findById(userDesigId)
                .orElseThrow(() -> new NotFoundException("Assignment not found: " + userDesigId));
        try {
            repo.delete(entity);
            log.info("UserDesignation revoked: {}", userDesigId);
        } catch (Exception ex) {
            throw new ActionFailedException("Failed to revoke designation assignment");
        }
    }

    @Override
    @Transactional
    public void revokeByUserAndDesignation(Long userId, Long designationId) {
        if (!repo.existsByUserIdAndDesignationId(userId, designationId)) {
            throw new NotFoundException("Assignment not found for user " + userId + " and designation " + designationId);
        }
        try {
            repo.deleteByUserIdAndDesignationId(userId, designationId);
            log.info("UserDesignation revoked for user {} designation {}", userId, designationId);
        } catch (Exception ex) {
            throw new ActionFailedException("Failed to revoke designation assignment");
        }
    }
}