package com.wms.user.infrastructure.adapter.outbound.persistence.designation.adapter;

import com.wms.user.application.port.out.UserDesignationRepositoryPort;
import com.wms.user.infrastructure.adapter.outbound.persistence.designation.entity.UserDesignationEntity;
import com.wms.user.infrastructure.adapter.outbound.persistence.designation.repo.UserDesignationJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserDesignationRepositoryAdapter implements UserDesignationRepositoryPort {

    private final UserDesignationJpaRepository repo;

    @Override public UserDesignationEntity save(UserDesignationEntity e)       { return repo.save(e); }
    @Override public Optional<UserDesignationEntity> findById(Long id)          { return repo.findById(id); }
    @Override public boolean existsById(Long id)                                { return repo.existsById(id); }
    @Override public void delete(UserDesignationEntity e)                       { repo.delete(e); }
    @Override public void deleteById(Long id)                                   { repo.deleteById(id); }
    @Override public Page<UserDesignationEntity> findByUserId(Long userId, Pageable p) {
        return repo.findByUser_UserId(userId, p);
    }
    @Override public Page<UserDesignationEntity> findByDesignationId(Long desigId, Pageable p) {
        return repo.findByDesignation_DesignationId(desigId, p);
    }
    @Override public boolean existsByUserIdAndDesignationId(Long userId, Long designationId) {
        return repo.existsByUser_UserIdAndDesignation_DesignationId(userId, designationId);
    }
    @Override @Transactional
    public void deleteByUserIdAndDesignationId(Long userId, Long designationId) {
        repo.deleteByUser_UserIdAndDesignation_DesignationId(userId, designationId);
    }
}