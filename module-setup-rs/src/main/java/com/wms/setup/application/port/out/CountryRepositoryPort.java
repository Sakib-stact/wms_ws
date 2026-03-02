package com.wms.setup.application.port.out;

import com.wms.setup.infrastructure.adapter.outbound.persistence.country.entity.Country;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface CountryRepositoryPort {

    Country save(Country country);

    Optional<Country> findById(Integer countryId);

    Page<Country> findAll(Pageable pageable);

    void deleteById(Integer countryId);

    boolean existsByIso(String iso);
}
