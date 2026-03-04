package com.wms.warehouse.application.service;

import com.wms.warehouse.application.port.in.RcvQualityVerificationUseCase;
import com.wms.warehouse.application.port.out.RcvProcessRepoPort;
import com.wms.warehouse.application.port.out.RcvQualityVerificationRepoPort;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvqualityverification.*;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvprocess.entity.RcvProcessEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvqualityverification.entity.RcvQualityVerificationEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class RcvQualityVerificationService
        implements RcvQualityVerificationUseCase {

    private final RcvQualityVerificationRepoPort repoPort;
    private final RcvProcessRepoPort processRepoPort;

    @Override
    @Transactional
    public RcvQualityVerificationResponse create(
            RcvQualityVerificationCreateRequest request) {

        log.info("Creating Quality Verification for process ID: {}", request.getProcessId());

        RcvProcessEntity process = processRepoPort.findById(request.getProcessId())
                .orElseThrow(() -> new IllegalArgumentException("Process not found"));

        RcvQualityVerificationEntity entity = new RcvQualityVerificationEntity();
        entity.setProcess(process);
        entity.setInspectedById(request.getInspectedById());
        entity.setReviewedById(request.getReviewedById());
        entity.setApprovedById(request.getApprovedById());
        entity.setRefSopNo(request.getRefSopNo());
        entity.setRemarks(request.getRemarks());

        log.info("Quality Verification created successfully with ID: {}", entity.getQualityVId());

        return toResponse(repoPort.save(entity));
    }

    @Override
    @Transactional
    public RcvQualityVerificationResponse update(
            Long qualityVId,
            RcvQualityVerificationUpdateRequest request) {

        log.info("Updating Quality Verification ID: {}", qualityVId);

        RcvQualityVerificationEntity entity = repoPort.findById(qualityVId)
                .orElseThrow(() -> new IllegalArgumentException("Quality Verification not found"));

        if (request.getProcessId() != null) {
            RcvProcessEntity process = processRepoPort.findById(request.getProcessId())
                    .orElseThrow(() -> new IllegalArgumentException("Process not found"));
            entity.setProcess(process);
        }

        if (request.getInspectedById() != null)
            entity.setInspectedById(request.getInspectedById());

        if (request.getReviewedById() != null)
            entity.setReviewedById(request.getReviewedById());

        if (request.getApprovedById() != null)
            entity.setApprovedById(request.getApprovedById());

        if (request.getRefSopNo() != null)
            entity.setRefSopNo(request.getRefSopNo());

        if (request.getRemarks() != null)
            entity.setRemarks(request.getRemarks());

        log.info("Quality Verification updated successfully with ID: {}", qualityVId);

        return toResponse(repoPort.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public RcvQualityVerificationResponse getById(Long qualityVId) {

        log.info("Fetching Quality Verification with ID: {}", qualityVId);

        RcvQualityVerificationEntity entity = repoPort.findById(qualityVId)
                .orElseThrow(() -> new IllegalArgumentException("Quality Verification not found"));

        return toResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RcvQualityVerificationResponse> getAll(Pageable pageable, String searchTerm) {

        log.info("Fetching all Quality Verification with page: {}, size: {}",
                pageable.getPageNumber(),
                pageable.getPageSize());

        Page<RcvQualityVerificationEntity> page =
                (searchTerm == null || searchTerm.isBlank())
                        ? repoPort.findAll(pageable)
                        : repoPort.search(searchTerm, pageable);

        return page.map(this::toResponse);
    }

    @Override
    @Transactional
    public void softDelete(Long qualityVId) {

        log.info("Deleting Quality Verification with ID: {}", qualityVId);

        if (repoPort.findById(qualityVId).isEmpty()) {
            throw new IllegalArgumentException("Quality Verification not found");
        }

        log.info("Quality Verification deleted successfully with ID: {}", qualityVId);

        repoPort.deleteById(qualityVId);
    }

    private RcvQualityVerificationResponse toResponse(
            RcvQualityVerificationEntity entity) {

        RcvQualityVerificationResponse response =
                new RcvQualityVerificationResponse();

        response.setQualityVId(entity.getQualityVId());
        response.setProcessId(entity.getProcess().getProcessId());
        response.setInspectedById(entity.getInspectedById());
        response.setReviewedById(entity.getReviewedById());
        response.setApprovedById(entity.getApprovedById());
        response.setRefSopNo(entity.getRefSopNo());
        response.setRemarks(entity.getRemarks());

        return response;
    }
}