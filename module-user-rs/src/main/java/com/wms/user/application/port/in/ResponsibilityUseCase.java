package com.wms.user.application.port.in;

import com.wms.user.infrastructure.adapter.inbound.rest.dto.responsibility.ResponsibilityCreateRequest;
import com.wms.user.infrastructure.adapter.inbound.rest.dto.responsibility.ResponsibilityUpdateRequest;
import com.wms.user.infrastructure.adapter.outbound.persistence.responsibility.entity.ResponsibilityEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ResponsibilityUseCase {
    ResponsibilityEntity create(ResponsibilityCreateRequest request);
    ResponsibilityEntity updatePartial(Long resId, ResponsibilityUpdateRequest request);
    ResponsibilityEntity getById(Long resId);
    Page<ResponsibilityEntity> listByDesignation(Long designationId, Pageable pageable);
    Page<ResponsibilityEntity> list(Pageable pageable);
    Page<ResponsibilityEntity> search(String searchTerm, Pageable pageable);
    void softDelete(Long resId);
    void hardDelete(Long resId);
}