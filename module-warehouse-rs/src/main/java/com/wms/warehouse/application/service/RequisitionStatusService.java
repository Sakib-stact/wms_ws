package com.wms.warehouse.application.service;

import com.wms.warehouse.application.port.in.RequisitionStatusUseCase;
import com.wms.warehouse.application.port.out.RequisitionStatusRepoPort;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.requisitionstatus.RequisitionStatusCreateRequest;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.requisitionstatus.RequisitionStatusResponse;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.requisitionstatus.RequisitionStatusUpdateRequest;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.requisitionstatus.entity.RequisitionStatusEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class RequisitionStatusService implements RequisitionStatusUseCase {

    private final RequisitionStatusRepoPort repoPort;

    @Override
    @Transactional
    public RequisitionStatusResponse create(RequisitionStatusCreateRequest request) {

        log.info("Creating RequisitionStatus for Req ID: {}", request.getReqId());

        RequisitionStatusEntity entity = new RequisitionStatusEntity();
        entity.setReqId(request.getReqId());
        entity.setStatus(request.getStatus());

        RequisitionStatusEntity saved = repoPort.save(entity);

        log.info("RequisitionStatus created successfully with ID: {}", saved.getReqStatusId());

        return toResponse(saved);
    }

    @Override
    @Transactional
    public RequisitionStatusResponse update(Long reqStatusId, RequisitionStatusUpdateRequest request) {

        log.info("Updating RequisitionStatus with ID: {}", reqStatusId);

        RequisitionStatusEntity existing = repoPort.findById(reqStatusId)
                .orElseThrow(() -> new IllegalArgumentException("RequisitionStatus not found"));

        if (request.getReqId() != null) {
            existing.setReqId(request.getReqId());
        }

        if (request.getStatus() != null) {
            existing.setStatus(request.getStatus());
        }

        return toResponse(repoPort.save(existing));
    }

    @Override
    @Transactional(readOnly = true)
    public RequisitionStatusResponse getById(Long reqStatusId) {

        log.info("Fetching RequisitionStatus with ID: {}", reqStatusId);

        RequisitionStatusEntity entity = repoPort.findById(reqStatusId)
                .orElseThrow(() -> new IllegalArgumentException("RequisitionStatus not found"));

        return toResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RequisitionStatusResponse> getAll(Pageable pageable, String searchTerm) {

        log.info("Fetching RequisitionStatus page: {}, size: {}",
                pageable.getPageNumber(),
                pageable.getPageSize());

        Page<RequisitionStatusEntity> page =
                (searchTerm == null || searchTerm.isBlank())
                        ? repoPort.findAll(pageable)
                        : repoPort.search(searchTerm, pageable);

        return page.map(this::toResponse);
    }

    @Override
    @Transactional
    public void softDelete(Long reqStatusId) {

        log.info("Deleting RequisitionStatus with ID: {}", reqStatusId);

        if (repoPort.findById(reqStatusId).isEmpty()) {
            throw new IllegalArgumentException("RequisitionStatus not found");
        }

        log.info("RequisitionStatus deleted successfully with ID: {}", reqStatusId);

        repoPort.deleteById(reqStatusId);
    }

    private RequisitionStatusResponse toResponse(RequisitionStatusEntity entity) {

        RequisitionStatusResponse response = new RequisitionStatusResponse();
        response.setReqStatusId(entity.getReqStatusId());
        response.setReqId(entity.getReqId());
        response.setStatus(entity.getStatus());
        return response;
    }
}

