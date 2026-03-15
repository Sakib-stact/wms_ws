package com.wms.warehouse.domain.service;

import com.wms.warehouse.domain.model.Bay;
import com.wms.warehouse.domain.port.inbound.BayUseCase;
import com.wms.warehouse.domain.port.outbound.BayRepoPort;
import com.wms.warehouse.domain.port.outbound.LevelRepoPort;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.bay.BayCreateRequest;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.bay.BayResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BaySetupService implements BayUseCase {
    private BayRepoPort bayRepoPort;
    private LevelRepoPort levelRepoPort;

    public BaySetupService(BayRepoPort bayRepoPort, LevelRepoPort levelRepoPort) {
        this.bayRepoPort = bayRepoPort;
        this.levelRepoPort = levelRepoPort;
    }

    @Override
    public List<BayResponse> create(BayCreateRequest request) {

        return List.of();
    }

    @Override
    public Bay update(Long rowId, Bay request) {
        return null;
    }

    @Override
    public Bay getById(Long bayId) {
        return null;
    }

    @Override
    public Page<Bay> getAllByRowId(Long rowId, Pageable pageable) {
        return null;
    }
}
