package com.wms.warehouse.domain.service;

import com.wms.warehouse.domain.model.Level;
import com.wms.warehouse.domain.port.inbound.LevelUseCase;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public class LevelSetupService implements LevelUseCase {

    @Override
    public List<Level> create(Level request) {
        return List.of();
    }

    @Override
    public Level update(Long bayId, Level request) {
        return null;
    }

    @Override
    public Level getById(Long levelId) {
        return null;
    }

    @Override
    public Page<Level> getAllByRowId(Long bayId, Pageable pageable) {
        return null;
    }
}
