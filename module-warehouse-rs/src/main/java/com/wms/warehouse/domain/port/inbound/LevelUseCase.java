package com.wms.warehouse.domain.port.inbound;

import com.wms.warehouse.domain.model.Bay;
import com.wms.warehouse.domain.model.Level;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.bay.BayResponse;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.level.LevelResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface LevelUseCase {
    List<Level> create(Level request);

    Level update(Long bayId, Level request);

    LevelResponse getById(Long levelId);

    Page<Level> getAllByRowId(Long bayId, Pageable pageable);

    Page<LevelResponse> getAll(Pageable pageable);

    Page<LevelResponse> getAllByBayId(Long bayId, Pageable pageable);
}
