package com.wms.setup.application.port.in;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.app.AppCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.app.AppResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.app.AppUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AppUseCase {

    AppResponse create(AppCreateRequest request);

    AppResponse update(Long appId, AppUpdateRequest request);

    AppResponse getById(Long appId);

    Page<AppResponse> getAll(Pageable pageable);

    void softDelete(Long appId);
}
