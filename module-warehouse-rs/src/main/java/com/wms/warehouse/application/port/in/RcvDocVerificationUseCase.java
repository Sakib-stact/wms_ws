package com.wms.warehouse.application.port.in;

import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.rcvdocverification.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RcvDocVerificationUseCase {

    RcvDocVerificationResponse create(RcvDocVerificationCreateRequest request);

    RcvDocVerificationResponse update(Long id, RcvDocVerificationUpdateRequest request);

    RcvDocVerificationResponse getById(Long id);

    Page<RcvDocVerificationResponse> getAll(Pageable pageable);

    void softDelete(Long id);
}