package com.wms.warehouse.domain.port.outbound;

import com.wms.warehouse.domain.model.Level;

import java.util.List;

public interface LevelRepoPort {
    Level save(Level level);
}
