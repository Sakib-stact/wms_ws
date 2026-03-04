package com.wms.setup.application.service;

import com.wms.setup.application.port.in.RcvParamUseCase;
import com.wms.setup.application.port.out.RcvParamRepoPort;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.rcvparam.RcvParamCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.rcvparam.RcvParamResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.rcvparam.RcvParamUpdateRequest;
import com.wms.setup.infrastructure.adapter.outbound.persistence.rcvparam.entity.RcvParamEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
@Slf4j
public class RcvParamService implements RcvParamUseCase {

    private final RcvParamRepoPort repoPort;

    @Override
    @Transactional
    public RcvParamResponse create(RcvParamCreateRequest request) {

        log.info("Creating RCV param with code: {}", request.getParamCode());

        if (repoPort.existsByParamCode(request.getParamCode())) {
            throw new IllegalArgumentException("Parameter code already exists");
        }

        RcvParamEntity entity = new RcvParamEntity();
        entity.setParamCode(request.getParamCode().toUpperCase());
        entity.setParamLabel(request.getParamLabel());

        RcvParamEntity saved = repoPort.save(entity);

        log.info("RCV param created successfully with ID: {}", saved.getParamId());

        return toResponse(saved);
    }

    @Override
    @Transactional
    public RcvParamResponse update(Integer paramId, RcvParamUpdateRequest request) {

        log.info("Updating RCV param with ID: {}", paramId);

        RcvParamEntity existing = repoPort.findById(paramId)
                .orElseThrow(() -> new IllegalArgumentException("RCV param not found"));

        if (request.getParamCode() != null && !request.getParamCode().isBlank()) {
            existing.setParamCode(request.getParamCode());
        }

        if (request.getParamLabel() != null && !request.getParamLabel().isBlank()) {
            existing.setParamLabel(request.getParamLabel());
        }

        log.info("RCV param updated successfully with ID: {}", paramId);

        return toResponse(repoPort.save(existing));
    }

    @Override
    @Transactional(readOnly = true)
    public RcvParamResponse getById(Integer paramId) {

        log.info("Fetching RCV param with ID: {}", paramId);

        RcvParamEntity entity = repoPort.findById(paramId)
                .orElseThrow(() -> new IllegalArgumentException("RCV param not found"));

        return toResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RcvParamResponse> getAll(Pageable pageable, String searchTerm) {

        log.info("Fetching all RCV params with page: {}, size: {}",
                pageable.getPageNumber(),
                pageable.getPageSize());

        Page<RcvParamEntity> page =
                (searchTerm == null || searchTerm.isBlank())
                        ? repoPort.findAll(pageable)
                        : repoPort.search(searchTerm, pageable);

        return page.map(this::toResponse);
    }

    @Override
    @Transactional
    public void softDelete(Integer paramId) {

        log.info("Deleting RCV param with ID: {}", paramId);

        if (repoPort.findById(paramId).isEmpty()) {
            throw new IllegalArgumentException("RCV param not found");
        }

        log.info("RCV param deleted successfully with ID: {}", paramId);

        repoPort.deleteById(paramId);
    }

    private RcvParamResponse toResponse(RcvParamEntity entity) {

        RcvParamResponse response = new RcvParamResponse();
        response.setParamId(entity.getParamId());
        response.setParamCode(entity.getParamCode());
        response.setParamLabel(entity.getParamLabel());
        return response;
    }
}