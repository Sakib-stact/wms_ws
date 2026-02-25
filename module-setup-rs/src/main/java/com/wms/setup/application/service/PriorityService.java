package com.wms.setup.application.service;

import com.wms.setup.application.port.out.CountryRepositoryPort;
import com.wms.setup.application.port.in.PriorityUseCase;
import com.wms.setup.application.port.out.PriorityRepoPort;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.priority.PriorityCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.priority.PriorityResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.priority.PriorityUpdateRequest;
import com.wms.setup.infrastructure.adapter.outbound.persistence.country.entity.Country;
import com.wms.setup.infrastructure.adapter.outbound.persistence.priority.entity.PriorityEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
@Slf4j
public class PriorityService implements PriorityUseCase {

    private final PriorityRepoPort priorityRepoPort;

    @Override
    @Transactional
    public PriorityResponse create(PriorityCreateRequest request) {

        log.info("Creating priority with code: {}", request.getPriorityCode());

        if (priorityRepoPort.existsByPriorityCode(request.getPriorityCode())) {
            throw new IllegalArgumentException("Priority code already exists");
        }

        PriorityEntity priority = new PriorityEntity();
        priority.setPriorityCode(request.getPriorityCode());
        priority.setPriorityLabel(request.getPriorityLabel());
        priority.setTypeCode(request.getTypeCode());

        PriorityEntity saved = priorityRepoPort.save(priority);

        log.info("Priority created successfully with ID: {}", saved.getPriorityId());

        return toResponse(saved);
    }

    @Override
    @Transactional
    public PriorityResponse update(Integer priorityId, PriorityUpdateRequest request) {

        log.info("Updating priority with ID: {}", priorityId);

        PriorityEntity existing = priorityRepoPort.findById(priorityId)
                .orElseThrow(() -> new IllegalArgumentException("Priority not found"));

        if (request.getPriorityCode() != null && !request.getPriorityCode().isBlank()) {
            existing.setPriorityCode(request.getPriorityCode());
        }

        if (request.getPriorityLabel() != null && !request.getPriorityLabel().isBlank()) {
            existing.setPriorityLabel(request.getPriorityLabel());
        }

        if (request.getTypeCode() != null && !request.getTypeCode().isBlank()) {
            existing.setTypeCode(request.getTypeCode());
        }

        PriorityEntity updated = priorityRepoPort.save(existing);

        log.info("Priority updated successfully with ID: {}", priorityId);

        return toResponse(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public PriorityResponse getById(Integer priorityId) {

        log.info("Fetching priority with ID: {}", priorityId);

        PriorityEntity priority = priorityRepoPort.findById(priorityId)
                .orElseThrow(() -> new IllegalArgumentException("Priority not found"));

        return toResponse(priority);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PriorityResponse> getAll(Pageable pageable, String searchTerm) {

        log.info("Fetching all priorities with page: {}, size: {}",
                pageable.getPageNumber(),
                pageable.getPageSize());

        Page<PriorityEntity> page = (searchTerm == null || searchTerm.isBlank())
                ? priorityRepoPort.findAll(pageable)
                : priorityRepoPort.search(searchTerm, pageable);

        return page.map(this::toResponse);
    }

    @Override
    @Transactional
    public void softDelete(Integer priorityId) {

        log.info("Deleting priority with ID: {}", priorityId);

        if (priorityRepoPort.findById(priorityId).isEmpty()) {
            throw new IllegalArgumentException("Priority not found");
        }

        priorityRepoPort.deleteById(priorityId);

        log.info("Priority deleted successfully with ID: {}", priorityId);
    }

    private PriorityResponse toResponse(PriorityEntity priority) {

        PriorityResponse response = new PriorityResponse();
        response.setPriorityId(priority.getPriorityId());
        response.setPriorityCode(priority.getPriorityCode());
        response.setPriorityLabel(priority.getPriorityLabel());
        response.setTypeCode(priority.getTypeCode());
        return response;
    }
}
