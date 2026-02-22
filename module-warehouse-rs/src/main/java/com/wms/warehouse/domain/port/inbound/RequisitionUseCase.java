package com.wms.warehouse.domain.port.inbound;

import com.wms.warehouse.domain.model.Requision;

public interface RequisitionUseCase {
    void save(Requision requision);
}
