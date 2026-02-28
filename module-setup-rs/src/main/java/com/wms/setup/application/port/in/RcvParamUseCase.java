package com.wms.setup.application.port.in;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.rcvparam.RcvParamCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.rcvparam.RcvParamResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.rcvparam.RcvParamUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RcvParamUseCase {

    RcvParamResponse create(RcvParamCreateRequest request);

    RcvParamResponse update(Integer paramId, RcvParamUpdateRequest request);

    RcvParamResponse getById(Integer paramId);

    Page<RcvParamResponse> getAll(Pageable pageable, String searchTerm);

    void softDelete(Integer paramId);
}