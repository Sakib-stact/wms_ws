package com.wms.setup.infrastructure.adapter.outbound.persistence.floor.adapter;

import com.wms.setup.application.port.out.FloorRepoPort;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor.FloorCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor.FloorResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.mapper.FloorMapper;
import com.wms.setup.infrastructure.adapter.outbound.persistence.building.entity.BuildingEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.building.repo.BuildingJpaRepo;
import com.wms.setup.infrastructure.adapter.outbound.persistence.floor.entity.FloorEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.floor.repo.FloorJpaRepo;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class FloorPersistanceAdapter implements FloorRepoPort {

    private FloorJpaRepo jpaRepo;
    private BuildingJpaRepo buildingJpaRepo;

//    @Autowired
//    private ModelMapper modelMapper;

    public FloorPersistanceAdapter(FloorJpaRepo jpaRepo,BuildingJpaRepo buildingJpaRepo) {
        this.jpaRepo = jpaRepo;
        this.buildingJpaRepo = buildingJpaRepo;
    }

    @Override
    public boolean existingFloorCode(String floreCode) {
        return jpaRepo.existsByFloorCode(floreCode);
    }

    @Override
    public void save(FloorCreateRequest floorCreateRequest) {
        BuildingEntity building = buildingJpaRepo
                .findById(floorCreateRequest.getBuildingId())
                .orElseThrow(() ->
                        new RuntimeException("Building not found with id: "
                                + floorCreateRequest.getBuildingId()));
        FloorEntity entity = FloorMapper.floor(floorCreateRequest,building);
        jpaRepo.save(entity);
    }

    @Override
    public List<FloorResponse> getAll() {
        return List.of();
    }

    @Override
    public FloorResponse findById() {
        return null;
    }
}
