package com.wms.warehouse.application.ports.in;

import com.wms.warehouse.domain.model.Requision;

public interface RequisitionUseCase {
    void save(Requision requision);
    Requision getById(int id);
}
