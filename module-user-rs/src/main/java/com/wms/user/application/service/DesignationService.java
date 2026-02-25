package com.wms.user.application.service;

import com.wms.commons.exception.ActionFailedException;
import com.wms.commons.exception.NotFoundException;
import com.wms.commons.exception.ValidationFailedException;
import com.wms.user.application.port.in.DesignationUseCase;
import com.wms.user.application.port.out.DesignationRepositoryPort;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.designation.DesignationCreateRequest;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.designation.DesignationUpdateRequest;
import com.wms.user.infrastructure.adapter.inbound.rest.mapper.DesignationMapper;
import com.wms.user.infrastructure.adapter.outbound.persistence.designation.entity.DesignationEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class DesignationService implements DesignationUseCase {

    private final DesignationRepositoryPort repo;

    @Override
    @Transactional
    public DesignationEntity create(DesignationCreateRequest request) {
        log.info("Creating new designation with code: {}", request.getDesigCode());

        if (repo.existsByDesigCode(request.getDesigCode())) {
            throw new ValidationFailedException("Designation code already exists");
        }

        if (repo.existsByDesigName(request.getDesigName())) {
            throw new ValidationFailedException("Designation name already exists");
        }

        DesignationEntity entity = DesignationMapper.toEntity(request);
        DesignationEntity saved = repo.save(entity);
        log.info("Designation created successfully with ID: {}", saved.getDesignationId());

        return saved;
    }

    @Override
    @Transactional
    public DesignationEntity updatePartial(Long designationId, DesignationUpdateRequest request) {
        log.info("Updating designation with ID: {}", designationId);

        DesignationEntity entity = repo.findById(designationId)
                .orElseThrow(() -> new NotFoundException("Designation not found with ID: " + designationId));

        if (request.getDesigCode() != null && !request.getDesigCode().equals(entity.getDesigCode())) {
            if (repo.existsByDesigCode(request.getDesigCode())) {
                throw new ValidationFailedException("Designation code already exists");
            }
        }

        if (request.getDesigName() != null && !request.getDesigName().equals(entity.getDesigName())) {
            if (repo.existsByDesigName(request.getDesigName())) {
                throw new ValidationFailedException("Designation name already exists");
            }
        }

        DesignationMapper.updateEntity(entity, request);

        DesignationEntity updated = repo.save(entity);
        log.info("Designation updated successfully with ID: {}", updated.getDesignationId());

        return updated;
    }

    @Override
    @Transactional(readOnly = true)
    public DesignationEntity getById(Long designationId) {
        log.info("Fetching designation with ID: {}", designationId);
        return repo.findById(designationId)
                .orElseThrow(() -> new NotFoundException("Designation not found with ID: " + designationId));
    }

    @Override
    @Transactional(readOnly = true)
    public DesignationEntity getByDesigCode(String desigCode) {
        log.info("Fetching designation with code: {}", desigCode);
        return repo.findByDesigCode(desigCode)
                .orElseThrow(() -> new NotFoundException("Designation not found with code: " + desigCode));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<DesignationEntity> list(Pageable pageable) {
        log.info("Fetching all designations with pagination");
        return repo.findAll(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<DesignationEntity> search(String searchTerm, Pageable pageable) {
        log.info("Searching designations with term: {}", searchTerm);
        return repo.search(searchTerm, pageable);
    }

    @Override
    @Transactional
    public void softDelete(Long designationId) {
        log.info("Soft deleting designation with ID: {}", designationId);

        DesignationEntity entity = repo.findById(designationId)
                .orElseThrow(() -> new NotFoundException("Designation not found with ID: " + designationId));

        try {
            repo.delete(entity);
            log.info("Designation soft deleted successfully with ID: {}", designationId);
        } catch (Exception ex) {
            log.error("Designation softDelete: ", ex);
            throw new ActionFailedException("Designation delete failed");
        }
    }

    @Override
    @Transactional
    public void hardDelete(Long designationId) {
        log.info("Hard deleting designation with ID: {}", designationId);

        if (!repo.existsById(designationId)) {
            throw new NotFoundException("Designation not found with ID: " + designationId);
        }

        try {
            repo.deleteById(designationId);
            log.info("Designation hard deleted successfully with ID: {}", designationId);
        } catch (Exception ex) {
            log.error("Designation hardDelete: ", ex);
            throw new ActionFailedException("Designation delete failed");
        }
    }
}