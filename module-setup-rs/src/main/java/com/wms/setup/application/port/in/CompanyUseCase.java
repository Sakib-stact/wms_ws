package com.wms.setup.application.port.in;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.company.CompanyCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.company.CompanyResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.company.CompanyUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CompanyUseCase {

    CompanyResponse create(CompanyCreateRequest request);

    CompanyResponse update(Long companyId,CompanyUpdateRequest request);

    CompanyResponse getById(Long companyId);

    Page<CompanyResponse> getAll(Pageable pageable);

    Page<CompanyResponse> search(String searchWord, Pageable pageable);

    void softDelete(Long id);





}
