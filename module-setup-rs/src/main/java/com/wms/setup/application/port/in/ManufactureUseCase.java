package com.wms.setup.application.port.in;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.manufacture.ManufactureCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.manufacture.ManufactureResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.manufacture.ManufactureUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ManufactureUseCase {

    ManufactureResponse create(ManufactureCreateRequest request);

    ManufactureResponse update(Integer mfId, ManufactureUpdateRequest request);

    ManufactureResponse getById(Integer mfId);

    Page<ManufactureResponse> getAll(Pageable pageable, String searchTerm);

    void softDelete(Integer mfId);
}