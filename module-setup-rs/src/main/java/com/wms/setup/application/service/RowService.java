package com.wms.setup.application.service;

import com.wms.commons.exception.NotFoundException;
import com.wms.setup.application.port.in.RowUseCase;
import com.wms.setup.application.port.out.RowRepoPort;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.row.RowCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.row.RowResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.row.RowUpdateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.mapper.RowMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class RowService implements RowUseCase {

    private final RowRepoPort repoPort;
    private final RowMapper rowMapper;

    @Override
    public RowResponse create(RowCreateRequest request) {
        return null;
    }

    @Override
    public RowResponse update(Long rowId, RowUpdateRequest request) {
        return null;
    }

    @Override
    @Transactional(readOnly = true)
    public RowResponse getById(Long rowId) {
        return repoPort.findById(rowId).map(rowMapper::toResponse)
                .orElseThrow(() -> new NotFoundException("Row not found with ID: " + rowId));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RowResponse> getAll(Pageable pageable) {
        return repoPort.findAll(pageable).map(rowMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RowResponse> getAllByZoneId(Long zoneId, Pageable pageable) {
        return repoPort.findAllByZone_ZoneId(zoneId, pageable).map(rowMapper::toResponse);
    }

    @Override
    public void softDelete(Long rowId) {
        repoPort.findById(rowId).orElseThrow(() -> new RuntimeException("Row not found with ID: " + rowId));
        repoPort.deleteById(rowId);
        log.info("Row deleted with ID: {}", rowId);
    }

}
