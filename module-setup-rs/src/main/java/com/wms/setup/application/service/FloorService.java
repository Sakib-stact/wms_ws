package com.wms.setup.application.service;

import com.wms.setup.application.port.in.FloorUseCase;
import com.wms.setup.application.port.out.FloorRepoPort;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor.FloorCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor.FloorResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class FloorService implements FloorUseCase {

    private FloorRepoPort repoPort;

    public FloorService(FloorRepoPort repoPort) {
        this.repoPort = repoPort;
    }

    @Override
    public void createFloor(FloorCreateRequest request) {
        log.info("Creating building with code: {}", request.getFloorCode());

        if (repoPort.existingFloorCode(request.getFloorCode())) {
            log.warn("Building with code '{}' already exists", request.getFloorCode());
            throw new IllegalArgumentException("Building with code '" + request.getFloorCode() + "' already exists");
        }
        repoPort.save(request);
        log.info("Saved Floor Request");
    }

    @Override
    public List<FloorResponse> getAllFloor() {
        List<FloorResponse> floorResponse=new ArrayList<>();
        return List.of();
    }

    @Override
    public FloorResponse getById(long id) {
        return null;
    }
}
