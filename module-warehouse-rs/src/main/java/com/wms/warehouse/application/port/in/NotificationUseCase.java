package com.wms.warehouse.application.port.in;

import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.notification.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface NotificationUseCase {

    NotificationResponse create(NotificationCreateRequest request);

    NotificationResponse update(Long id, NotificationUpdateRequest request);

    NotificationResponse getById(Long id);

    Page<NotificationResponse> getAll(Pageable pageable, String searchTerm);

    void softDelete(Long id);
}