package com.wms.warehouse.application.service;

import com.wms.warehouse.application.port.in.RcvProcessUseCase;
import com.wms.warehouse.application.port.out.NonComplianceRepoPort;
import com.wms.warehouse.application.port.out.NotificationRepoPort;
import com.wms.warehouse.application.port.out.RcvProcessRepoPort;
import com.wms.warehouse.application.port.out.RequisitionRepoPort;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvprocess.RcvProcessCreateRequest;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvprocess.RcvProcessResponse;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvprocess.RcvProcessUpdateRequest;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvprocess.entity.RcvProcessEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.requisition.entity.RequisitionEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class RcvProcessService implements RcvProcessUseCase {

    private final RcvProcessRepoPort repoPort;
    private final RequisitionRepoPort requisitionRepo;
    private final NonComplianceRepoPort nonComplianceRepo;
    private final NotificationRepoPort notificationRepo;

    @Override
    @Transactional
    public RcvProcessResponse create(RcvProcessCreateRequest request) {

        log.info("Creating Process");

        // Validate Requisition
        Integer requisitionId = Math.toIntExact(request.getReqId());

        RequisitionEntity requisition = requisitionRepo.findById(requisitionId)
                .orElseThrow(() -> new IllegalArgumentException("Requisition not found"));

        RcvProcessEntity entity = new RcvProcessEntity();
        entity.setRequisition(requisition);
        entity.setStepNo(request.getStepNo());
        entity.setIsPassed(request.getIsPassed());
        entity.setIsSendToNcz(request.getIsSendToNcz());

        if (request.getNcId() != null) {
            entity.setNonCompliance(
                    nonComplianceRepo.findById(request.getNcId())
                            .orElseThrow(() -> new IllegalArgumentException("NC not found"))
            );
        }

        if (request.getNotificationId() != null) {
            entity.setNotification(
                    notificationRepo.findById(request.getNotificationId())
                            .orElseThrow(() -> new IllegalArgumentException("Notification not found"))
            );
        }

        log.info("Process created successfully with ID: {}", entity.getProcessId());

        return toResponse(repoPort.save(entity));
    }

    @Override
    @Transactional
    public RcvProcessResponse update(Long processId, RcvProcessUpdateRequest request) {

        log.info("Updating Process with ID: {}", processId);

        RcvProcessEntity entity = repoPort.findById(processId)
                .orElseThrow(() -> new IllegalArgumentException("Process not found"));

        if (request.getStepNo() != null)
            entity.setStepNo(request.getStepNo());

        if (request.getIsPassed() != null)
            entity.setIsPassed(request.getIsPassed());

        if (request.getIsSendToNcz() != null)
            entity.setIsSendToNcz(request.getIsSendToNcz());

        log.info("Process updated successfully with ID: {}", processId);

        return toResponse(repoPort.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public RcvProcessResponse getById(Long processId) {

        log.info("Fetching Process with ID: {}", processId);

        return toResponse(repoPort.findById(processId)
                .orElseThrow(() -> new IllegalArgumentException("Process not found")));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RcvProcessResponse> getAll(Pageable pageable, Long reqId) {

        log.info("Fetching all Process with page: {}, size: {}",
                pageable.getPageNumber(),
                pageable.getPageSize());

        Page<RcvProcessEntity> page =
                (reqId == null)
                        ? repoPort.findAll(pageable)
                        : repoPort.search(reqId, pageable);

        return page.map(this::toResponse);
    }

    @Override
    @Transactional
    public void softDelete(Long processId) {

        log.info("Deleting Process with ID: {}", processId);

        repoPort.deleteById(processId);
    }

    private RcvProcessResponse toResponse(RcvProcessEntity entity) {

        RcvProcessResponse response = new RcvProcessResponse();
        response.setProcessId(entity.getProcessId());
        response.setReqId(entity.getRequisition().getReqId());

        if (entity.getNonCompliance() != null)
            response.setNcId(entity.getNonCompliance().getNcId());

        if (entity.getNotification() != null)
            response.setNotificationId(entity.getNotification().getNotificationId());

        response.setStepNo(entity.getStepNo());
        response.setIsPassed(entity.getIsPassed());
        response.setIsSendToNcz(entity.getIsSendToNcz());

        return response;
    }
}
