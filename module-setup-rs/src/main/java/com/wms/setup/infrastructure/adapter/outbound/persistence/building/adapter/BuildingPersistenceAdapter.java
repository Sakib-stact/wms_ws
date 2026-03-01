package com.wms.setup.infrastructure.adapter.outbound.persistence.building.adapter;

import com.wms.setup.application.port.out.BuildingRepoPort;
import com.wms.setup.infrastructure.adapter.outbound.persistence.building.entity.BuildingEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.building.repo.BuildingJpaRepo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class BuildingPersistenceAdapter implements BuildingRepoPort {
    BuildingJpaRepo buildingJpaRepo;

     public BuildingPersistenceAdapter(BuildingJpaRepo buildingJpaRepo) {
        this.buildingJpaRepo = buildingJpaRepo;
    }

    @Override
    public boolean existsByBuildingCode(String buildingCode) {
        return buildingJpaRepo.existsByBuildingCode((buildingCode));
    }

    @Override
    public BuildingEntity save(BuildingEntity building) {
         BuildingEntity saved = buildingJpaRepo.save(building);
         //Here call floors and save them with the building id


        return saved;
    }

    @Override
    public Page<BuildingEntity> getAll(Pageable pageable) {
        return buildingJpaRepo.findAll(pageable);
    }

    @Override
    public Optional<BuildingEntity> findById(Long id) {
        return buildingJpaRepo.findById(id);
    }

    @Override
    public void deleteById(Long id) {
        buildingJpaRepo.deleteById(id);
    }
}
