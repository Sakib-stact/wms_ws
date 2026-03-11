package com.wms.warehouse.application.service;

import com.wms.warehouse.application.port.in.RcvDocVerificationUseCase;
import com.wms.warehouse.application.port.out.RcvDocVerificationRepoPort;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvdocverification.*;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvdocverification.entity.RcvDocVerificationEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvprocess.entity.RcvProcessEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.documents.entity.DocumentEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvprocess.repo.RcvProcessJpaRepo;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.documents.repo.DocumentJpaRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class RcvDocVerificationService implements RcvDocVerificationUseCase {

    private final RcvDocVerificationRepoPort repoPort;
    private final RcvProcessJpaRepo processRepo;
    private final DocumentJpaRepo documentRepo;

    @Override
    @Transactional
    public RcvDocVerificationResponse create(RcvDocVerificationCreateRequest request) {

        log.info("Creating Doc Verification for process: {}", request.getProcessId());

        RcvProcessEntity process = processRepo.findById(request.getProcessId())
                .orElseThrow(() -> new IllegalArgumentException("Process not found"));

        DocumentEntity document = documentRepo.findById(request.getDocId())
                .orElseThrow(() -> new IllegalArgumentException("Document not found"));

        RcvDocVerificationEntity entity = new RcvDocVerificationEntity();
        entity.setProcess(process);
        entity.setDocument(document);
        entity.setDocTypeId(request.getDocTypeId());
        entity.setIsView(request.getIsView());
        entity.setIsPassed(request.getIsPassed());

        return toResponse(repoPort.save(entity));
    }

    @Override
    @Transactional
    public RcvDocVerificationResponse update(Long id, RcvDocVerificationUpdateRequest request) {

        log.info("Updating Doc Verification ID: {}", id);

        RcvDocVerificationEntity entity = repoPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Doc Verification not found"));

        if (request.getIsView() != null)
            entity.setIsView(request.getIsView());

        if (request.getIsPassed() != null)
            entity.setIsPassed(request.getIsPassed());

        if (request.getDocTypeId() != null)
            entity.setDocTypeId(request.getDocTypeId());

        log.info("After mapping docTypeId: {}", entity.getDocTypeId());

        return toResponse(repoPort.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public RcvDocVerificationResponse getById(Long id) {

        log.info("Fetching Doc Verification ID: {}", id);

        return repoPort.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new IllegalArgumentException("Doc Verification not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RcvDocVerificationResponse> getAll(Pageable pageable) {

        log.info("Fetching all Doc Verifications");

        return repoPort.findAll(pageable)
                .map(this::toResponse);
    }

    @Override
    @Transactional
    public void softDelete(Long id) {

        log.info("Deleting Doc Verification ID: {}", id);

        repoPort.deleteById(id);
    }

    private RcvDocVerificationResponse toResponse(RcvDocVerificationEntity entity) {

        RcvDocVerificationResponse r = new RcvDocVerificationResponse();
        r.setDocVerificationId(entity.getDocVerificationId());
        r.setProcessId(entity.getProcess().getProcessId());
        r.setDocId(entity.getDocument().getDocId());
        r.setDocTypeId(entity.getDocTypeId());
        r.setIsView(entity.getIsView());
        r.setIsPassed(entity.getIsPassed());
        return r;
    }
}