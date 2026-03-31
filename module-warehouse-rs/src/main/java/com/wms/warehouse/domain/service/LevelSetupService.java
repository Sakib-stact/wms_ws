package com.wms.warehouse.domain.service;

import com.wms.commons.exception.NotFoundException;
import com.wms.warehouse.domain.model.Level;
import com.wms.warehouse.domain.port.inbound.LevelUseCase;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.bay.BayResponse;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.level.LevelResponse;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.mapper.LevelMapper;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bay.entitys.BayEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bay.repo.BayJpaRepo;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bayLevel.entitys.LevelEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bayLevel.repo.LevelJpaRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
@Transactional
public class LevelSetupService implements LevelUseCase {

    private final LevelJpaRepo levelJpaRepo;
    private final LevelMapper levelMapper;
    private final BayJpaRepo bayJpaRepo;


    @Override
    public List<Level> create(Level request) {
        return List.of();
    }

    @Override
    public Level update(Long bayId, Level request) {
        return null;
    }

    @Override
    public LevelResponse getById(Long levelId) {
        LevelEntity level = levelJpaRepo.findById(levelId)
                .orElseThrow(() -> new NotFoundException("Level not found with ID: " + levelId));
        return levelMapper.toResponse(level);
    }

    @Override
    public Page<Level> getAllByRowId(Long bayId, Pageable pageable) {
        return null;
    }

    @Override
    public Page<LevelResponse> getAll(Pageable pageable) {
        return levelJpaRepo.findAll(pageable).map(levelMapper::toResponse);
    }

    @Override
    public Page<LevelResponse> getAllByBayId(Long bayId, Pageable pageable) {
        BayEntity bay = bayJpaRepo.findById(bayId)
                .orElseThrow(() -> new NotFoundException("Bay not found with ID: " + bayId));
        return levelJpaRepo.findAllByBay(bay, pageable).map(levelMapper::toResponse);
    }
}
