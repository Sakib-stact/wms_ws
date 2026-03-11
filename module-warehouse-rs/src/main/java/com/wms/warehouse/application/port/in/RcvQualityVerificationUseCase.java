package com.wms.warehouse.application.port.in;

import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvqualityverification.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RcvQualityVerificationUseCase {

    RcvQualityVerificationResponse create(RcvQualityVerificationCreateRequest request);

    RcvQualityVerificationResponse update(Long qualityVId, RcvQualityVerificationUpdateRequest request);

    RcvQualityVerificationResponse getById(Long qualityVId);

    Page<RcvQualityVerificationResponse> getAll(Pageable pageable, String searchTerm);

    void softDelete(Long qualityVId);
}