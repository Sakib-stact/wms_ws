package com.wms.user.application.service;

import com.wms.commons.exception.ActionFailedException;
import com.wms.commons.exception.NotFoundException;
import com.wms.commons.exception.ValidationFailedException;
import com.wms.user.application.port.in.ResponsibilityUseCase;
import com.wms.user.application.port.out.DesignationRepositoryPort;
import com.wms.user.application.port.out.ResponsibilityRepositoryPort;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.responsibility.ResponsibilityCreateRequest;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.responsibility.ResponsibilityUpdateRequest;
import com.wms.user.infrastructure.adapter.inbound.rest.mapper.ResponsibilityMapper;
import com.wms.user.infrastructure.adapter.outbound.persistence.designation.entity.DesignationEntity;
import com.wms.user.infrastructure.adapter.outbound.persistence.responsibility.entity.ResponsibilityEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class ResponsibilityService implements ResponsibilityUseCase {

    private final ResponsibilityRepositoryPort repo;
    private final DesignationRepositoryPort    designationRepo;
    private final ResponsibilityMapper         mapper;

    @Override
    @Transactional
    public ResponsibilityEntity create(ResponsibilityCreateRequest request) {
        log.info("Creating responsibility: {}", request.getResCode());

        DesignationEntity designation = designationRepo.findById(request.getDesignationId())
                .orElseThrow(() -> new NotFoundException(
                        "Designation not found: " + request.getDesignationId()));

        if (repo.existsByResCode(request.getResCode())) {
            throw new ValidationFailedException(
                    "Responsibility code already exists: " + request.getResCode());
        }

        ResponsibilityEntity entity = mapper.toEntity(request);
        entity.setDesignation(designation);

        ResponsibilityEntity saved = repo.save(entity);
        log.info("Responsibility created: {}", saved.getResId());
        return saved;
    }

    @Override
    @Transactional
    public ResponsibilityEntity updatePartial(Long resId, ResponsibilityUpdateRequest request) {
        log.info("Updating responsibility: {}", resId);

        ResponsibilityEntity entity = repo.findById(resId)
                .orElseThrow(() -> new NotFoundException("Responsibility not found: " + resId));


        if (request.getDesignationId() != null &&
                !request.getDesignationId().equals(entity.getDesignation().getDesignationId())) {

            DesignationEntity newDesignation = designationRepo.findById(request.getDesignationId())
                    .orElseThrow(() -> new NotFoundException(
                            "Designation not found: " + request.getDesignationId()));
            entity.setDesignation(newDesignation);
        }

        if (request.getResCode() != null &&
                !request.getResCode().equals(entity.getResCode())) {
            if (repo.existsByResCode(request.getResCode())) {
                throw new ValidationFailedException(
                        "Responsibility code already exists: " + request.getResCode());
            }
        }

        mapper.updateEntity(request, entity);
        return repo.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public ResponsibilityEntity getById(Long resId) {
        return repo.findById(resId)
                .orElseThrow(() -> new NotFoundException("Responsibility not found: " + resId));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ResponsibilityEntity> listByDesignation(Long designationId, Pageable pageable) {
        return repo.findByDesignationId(designationId, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ResponsibilityEntity> list(Pageable pageable) {
        return repo.findAll(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ResponsibilityEntity> search(String searchTerm, Pageable pageable) {
        return repo.search(searchTerm, pageable);
    }

    @Override
    @Transactional
    public void softDelete(Long resId) {
        ResponsibilityEntity entity = repo.findById(resId)
                .orElseThrow(() -> new NotFoundException("Responsibility not found: " + resId));
        try {
            repo.delete(entity);
        } catch (Exception ex) {
            throw new ActionFailedException("Responsibility delete failed");
        }
    }

    @Override
    @Transactional
    public void hardDelete(Long resId) {
        if (!repo.existsById(resId))
            throw new NotFoundException("Responsibility not found: " + resId);
        try {
            repo.deleteById(resId);
        } catch (Exception ex) {
            throw new ActionFailedException("Responsibility delete failed");
        }
    }
}