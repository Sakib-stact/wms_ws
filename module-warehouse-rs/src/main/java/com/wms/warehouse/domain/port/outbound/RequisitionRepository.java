package com.wms.warehouse.domain.port.outbound;

import com.wms.warehouse.domain.model.Requision;

public interface RequisitionRepository {
    void save(Requision requision);
}
