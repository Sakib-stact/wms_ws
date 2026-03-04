package com.wms.warehouse.application.service;

import com.wms.warehouse.application.port.in.RcvQualityBreakdownUseCase;
import com.wms.warehouse.application.port.out.RcvQualityBreakdownRepoPort;
import com.wms.warehouse.application.port.out.RcvQualityVerificationRepoPort;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvqualitybreakdown.*;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvqualitybreakdown.entity.RcvQualityBreakdownEntity;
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
public class RcvQualityBreakdownService
        implements RcvQualityBreakdownUseCase {

    private final RcvQualityBreakdownRepoPort repoPort;
    private final RcvQualityVerificationRepoPort verificationRepoPort;

    @Override
    @Transactional
    public RcvQualityBreakdownResponse create(RcvQualityBreakdownCreateRequest request) {

        log.info("Creating Quality Breakdown for quality verification ID: {}", request.getQualityVId());

        RcvQualityVerificationEntity verification =
                verificationRepoPort.findById(request.getQualityVId())
                        .orElseThrow(() -> new IllegalArgumentException("Quality verification not found"));

        RcvQualityBreakdownEntity entity = new RcvQualityBreakdownEntity();
        entity.setQualityVerification(verification);
        entity.setParamId(request.getParamId());
        entity.setIsChecked(request.getIsChecked());
        entity.setIsPassed(request.getIsPassed());
        entity.setIsDent(request.getIsDent());
        entity.setDentQty(request.getDentQty());
        entity.setRemarks(request.getRemarks());

        log.info("Quality Breakdown created successfully with ID: {}", entity.getBreakdownId());

        return toResponse(repoPort.save(entity));
    }

    @Override
    @Transactional
    public RcvQualityBreakdownResponse update(Long breakdownId,
                                              RcvQualityBreakdownUpdateRequest request) {

        log.info("Updating Quality Breakdown ID: {}", breakdownId);

        RcvQualityBreakdownEntity entity =
                repoPort.findById(breakdownId)
                        .orElseThrow(() -> new IllegalArgumentException("Breakdown not found"));

        if (request.getQualityVId() != null) {
            RcvQualityVerificationEntity verification =
                    verificationRepoPort.findById(request.getQualityVId())
                            .orElseThrow(() -> new IllegalArgumentException("Quality verification not found"));
            entity.setQualityVerification(verification);
        }

        if (request.getParamId() != null)
            entity.setParamId(request.getParamId());

        if (request.getIsChecked() != null)
            entity.setIsChecked(request.getIsChecked());

        if (request.getIsPassed() != null)
            entity.setIsPassed(request.getIsPassed());

        if (request.getIsDent() != null)
            entity.setIsDent(request.getIsDent());

        if (request.getDentQty() != null)
            entity.setDentQty(request.getDentQty());

        if (request.getRemarks() != null)
            entity.setRemarks(request.getRemarks());

        log.info("Quality Breakdown updated successfully with ID: {}", breakdownId);

        return toResponse(repoPort.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public RcvQualityBreakdownResponse getById(Long breakdownId) {

        log.info("Fetching Quality Breakdown with ID: {}", breakdownId);

        RcvQualityBreakdownEntity entity =
                repoPort.findById(breakdownId)
                        .orElseThrow(() -> new IllegalArgumentException("Breakdown not found"));

        return toResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RcvQualityBreakdownResponse> getAll(Pageable pageable, String searchTerm) {

        log.info("Fetching all Quality Breakdown with page: {}, size: {}",
                pageable.getPageNumber(),
                pageable.getPageSize());

        Page<RcvQualityBreakdownEntity> page =
                (searchTerm == null || searchTerm.isBlank())
                        ? repoPort.findAll(pageable)
                        : repoPort.search(searchTerm, pageable);

        return page.map(this::toResponse);
    }

    @Override
    @Transactional
    public void softDelete(Long breakdownId) {

        log.info("Deleting Quality Breakdown with ID: {}", breakdownId);

        if (repoPort.findById(breakdownId).isEmpty()) {
            throw new IllegalArgumentException("Breakdown not found");
        }

        log.info("Quality Breakdown deleted successfully with ID: {}", breakdownId);

        repoPort.deleteById(breakdownId);
    }

    private RcvQualityBreakdownResponse toResponse(RcvQualityBreakdownEntity entity) {

        RcvQualityBreakdownResponse response = new RcvQualityBreakdownResponse();
        response.setBreakdownId(entity.getBreakdownId());
        response.setQualityVId(entity.getQualityVerification().getQualityVId());
        response.setParamId(entity.getParamId());
        response.setIsChecked(entity.getIsChecked());
        response.setIsPassed(entity.getIsPassed());
        response.setIsDent(entity.getIsDent());
        response.setDentQty(entity.getDentQty());
        response.setRemarks(entity.getRemarks());

        return response;
    }
}