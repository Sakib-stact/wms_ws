package com.wms.setup.application.service;

import com.wms.setup.application.port.in.CountryUseCase;
import com.wms.setup.application.port.out.CountryRepositoryPort;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.country.CountryCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.country.CountryResponse;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.country.CountryUpdateRequest;
import com.wms.setup.infrastructure.adapter.outbound.persistence.country.entity.Country;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
@Slf4j
public class CountryService implements CountryUseCase {

    private final CountryRepositoryPort countryRepoPort;

//    @Override
//    @Transactional
//    public CountryResponse create(CountryCreateRequest request) {
//
//        log.info("Creating country with ISO: {}", request.getIso());
//
//        // Validate unique iso
//        if (countryRepoPort.existsByIso(request.getIso())) {
//            throw new IllegalArgumentException("Country with ISO '" + request.getIso() + "' already exists");
//        }
//
//        Country country = new Country();
//        country.setCountryName(request.getCountryName());
//        country.setNiceName(request.getNiceName());
//        country.setPhoneCode(request.getPhoneCode());
//        country.setIsoNumcode(request.getIsoNumcode());
//        country.setIso(request.getIso());
//        country.setIso3(request.getIso3());
//
//
//        Country saved = countryRepoPort.save(country);
//
//        log.info("Country created successfully with ID: {}", saved.getCountryId());
//
//        return toResponse(saved);
//    }

//    @Override
//    @Transactional
//    public CountryResponse update(Integer countryId, CountryUpdateRequest request) {
//
//        log.info("Updating country with ID: {}", countryId);
//
//        Country existing = countryRepoPort.findById(countryId)
//                .orElseThrow(() -> new IllegalArgumentException("Country not found with ID: " + countryId));
//
//        if (request.getCountryName() != null)
//            existing.setCountryName(request.getCountryName());
//
//        if (request.getNiceName() != null)
//            existing.setNiceName(request.getNiceName());
//
//        if (request.getPhoneCode() != null)
//            existing.setPhoneCode(request.getPhoneCode());
//
//        if (request.getIsoNumcode() != null)
//            existing.setIsoNumcode(request.getIsoNumcode());
//
//        if (request.getIso() != null)
//            existing.setIso(request.getIso());
//
//        if (request.getIso3() != null)
//            existing.setIso3(request.getIso3());
//
//        Country updated = countryRepoPort.save(existing);
//
//        log.info("Country updated successfully with ID: {}", countryId);
//
//        return toResponse(updated);
//    }

    @Override
    @Transactional(readOnly = true)
    public CountryResponse getById(Integer countryId) {

        log.info("Fetching country with ID: {}", countryId);

        Country country = countryRepoPort.findById(countryId)
                .orElseThrow(() -> new IllegalArgumentException("Country not found with ID: " + countryId));

        return toResponse(country);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CountryResponse> getAll(Pageable pageable) {

//        log.info("Fetching all countries");
        log.info("Fetching all countries with page: {}, size: {}",
                pageable.getPageNumber(),
                pageable.getPageSize());

        return countryRepoPort.findAll(pageable)
                .map(this::toResponse);
    }

    @Override
    @Transactional
    public void softDelete(Integer countryId) {

        log.info("Deleting country with ID: {}", countryId);

        if (countryRepoPort.findById(countryId).isEmpty()) {
            throw new IllegalArgumentException("Country not found with ID: " + countryId);
        }

        countryRepoPort.deleteById(countryId);

        log.info("Country deleted successfully with ID: {}", countryId);
    }

    private CountryResponse toResponse(Country country) {
        CountryResponse response = new CountryResponse();
        response.setCountryId(country.getCountryId());
        response.setCountryName(country.getCountryName());
        response.setNiceName(country.getNiceName());
        response.setPhoneCode(country.getPhoneCode());
        response.setIsoNumcode(country.getIsoNumcode());
        response.setIso(country.getIso());
        response.setIso3(country.getIso3());
        return response;
    }
}