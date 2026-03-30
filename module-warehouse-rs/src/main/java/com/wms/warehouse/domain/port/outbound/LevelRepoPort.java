package com.wms.warehouse.domain.port.outbound;

import com.wms.warehouse.domain.model.Bay;
import com.wms.warehouse.domain.model.Level;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bay.entitys.BayEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bayLevel.entitys.LevelEntity;

import java.util.List;

public interface LevelRepoPort {
    List<Level> saveAll(List<Level> levels);

    void deleteByBay(Long id);

//    List<LevelEntity> findByBayIdOrderByLevelIdAsc(Long id);

    void update(Bay bay, int levelQtyPerBay);

//    void deleteByBay(Long bay_id);
}
