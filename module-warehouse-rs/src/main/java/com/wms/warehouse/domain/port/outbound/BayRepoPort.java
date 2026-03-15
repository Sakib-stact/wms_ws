package com.wms.warehouse.domain.port.outbound;

import com.wms.warehouse.domain.model.Bay;

public interface BayRepoPort {
    Bay save(Bay bay);
}
