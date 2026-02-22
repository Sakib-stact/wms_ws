package com.wms.warehouse.domain.service;

import com.wms.warehouse.domain.model.Requision;
import com.wms.warehouse.domain.port.outbound.RequisitionRepository;
import com.wms.warehouse.domain.port.inbound.RequisitionUseCase;

public class RequisitionUseCaseService implements RequisitionUseCase {
    private RequisitionRepository repository;

    public RequisitionUseCaseService(RequisitionRepository repository) {
        this.repository = repository;
    }
    @Override
    public void save(Requision requision) {
        repository.save(requision);
    }
}
