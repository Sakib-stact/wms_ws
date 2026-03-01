package com.wms.setup.application.port.in;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.country.CountryCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.country.CountryResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.country.CountryUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CountryUseCase {

    //CountryResponse create(CountryCreateRequest request);

    //CountryResponse update(Integer countryId, CountryUpdateRequest request);

    CountryResponse getById(Integer countryId);

    Page<CountryResponse> getAll(Pageable pageable);

    void softDelete(Integer countryId);
}
