package com.wms.warehouse.application.service;

import com.wms.warehouse.application.port.in.RcvCleaningUseCase;
import com.wms.warehouse.application.port.out.RcvCleaningRepoPort;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvcleaning.RcvCleaningCreateRequest;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvcleaning.RcvCleaningResponse;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvcleaning.RcvCleaningUpdateRequest;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvcleaning.entity.RcvCleaningEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvprocess.entity.RcvProcessEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvprocess.repo.RcvProcessJpaRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
@Slf4j
public class RcvCleaningService implements RcvCleaningUseCase {

    private final RcvCleaningRepoPort repoPort;
    private final RcvProcessJpaRepo processJpaRepo;

    @Override
    @Transactional
    public RcvCleaningResponse create(RcvCleaningCreateRequest request) {

        log.info("Creating Rcv Cleaning for process ID: {}", request.getProcessId());

        RcvProcessEntity process = processJpaRepo.findById(request.getProcessId())
                .orElseThrow(() -> new IllegalArgumentException("Process not found"));

        RcvCleaningEntity entity = new RcvCleaningEntity();
        entity.setProcess(process);
        entity.setCleaningDate(request.getCleaningDate());
        entity.setIsPassed(request.getIsPassed());
        entity.setNote(request.getNote());

        RcvCleaningEntity saved = repoPort.save(entity);

        log.info("Rcv Cleaning created successfully with ID: {}", saved.getCleanId());

        return toResponse(saved);
    }

    @Override
    @Transactional
    public RcvCleaningResponse update(Long cleanId, RcvCleaningUpdateRequest request) {

        log.info("Updating Rcv Cleaning with ID: {}", cleanId);

        RcvCleaningEntity existing = repoPort.findById(cleanId)
                .orElseThrow(() -> new IllegalArgumentException("Cleaning record not found"));

        if (request.getCleaningDate() != null) {
            existing.setCleaningDate(request.getCleaningDate());
        }

        if (request.getIsPassed() != null) {
            existing.setIsPassed(request.getIsPassed());
        }

        if (request.getNote() != null && !request.getNote().isBlank()) {
            existing.setNote(request.getNote());
        }

        if (request.getProcessId() != null) {

            RcvProcessEntity process = processJpaRepo.findById(request.getProcessId())
                    .orElseThrow(() -> new IllegalArgumentException("Process not found"));

            existing.setProcess(process);
        }

        log.info("Rcv Cleaning updated successfully with ID: {}", cleanId);

        return toResponse(repoPort.save(existing));
    }

    @Override
    @Transactional(readOnly = true)
    public RcvCleaningResponse getById(Long cleanId) {

        log.info("Fetching Rcv Cleaning with ID: {}", cleanId);

        RcvCleaningEntity entity = repoPort.findById(cleanId)
                .orElseThrow(() -> new IllegalArgumentException("Cleaning record not found"));

        return toResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RcvCleaningResponse> getAll(Pageable pageable, String searchTerm) {

        log.info("Fetching all Rcv Cleaning records");

        Page<RcvCleaningEntity> page =
                (searchTerm == null || searchTerm.isBlank())
                        ? repoPort.findAll(pageable)
                        : repoPort.search(searchTerm, pageable);

        return page.map(this::toResponse);
    }

    @Override
    @Transactional
    public void softDelete(Long cleanId) {

        log.info("Deleting Rcv Cleaning with ID: {}", cleanId);

        if (repoPort.findById(cleanId).isEmpty()) {
            throw new IllegalArgumentException("Cleaning record not found");
        }

        repoPort.deleteById(cleanId);

        log.info("Rcv Cleaning deleted successfully with ID: {}", cleanId);
    }

    private RcvCleaningResponse toResponse(RcvCleaningEntity entity) {

        RcvCleaningResponse response = new RcvCleaningResponse();
        response.setCleanId(entity.getCleanId());
        response.setProcessId(entity.getProcess().getProcessId());
        response.setCleaningDate(entity.getCleaningDate());
        response.setIsPassed(entity.getIsPassed());
        response.setNote(entity.getNote());

        return response;
    }
}