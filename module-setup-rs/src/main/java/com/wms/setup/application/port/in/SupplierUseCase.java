package com.wms.setup.application.port.in;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.supplier.SupplierCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.supplier.SupplierResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.supplier.SupplierUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SupplierUseCase {

    SupplierResponse create(SupplierCreateRequest request);

    SupplierResponse update(Integer supplierId, SupplierUpdateRequest request);

    SupplierResponse getById(Integer supplierId);

    Page<SupplierResponse> getAll(Pageable pageable, String searchTerm);

    void softDelete(Integer supplierId);
}
