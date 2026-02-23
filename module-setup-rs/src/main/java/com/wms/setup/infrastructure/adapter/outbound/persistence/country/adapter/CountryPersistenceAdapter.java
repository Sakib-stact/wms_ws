package com.wms.setup.infrastructure.adapter.outbound.persistence.country.adapter;

import com.wms.setup.application.port.out.CountryRepositoryPort;
import com.wms.setup.infrastructure.adapter.outbound.persistence.country.entity.Country;
import com.wms.setup.infrastructure.adapter.outbound.persistence.country.repo.CountryJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CountryPersistenceAdapter implements CountryRepositoryPort {

    private final CountryJpaRepository countryJpaRepo;

    @Override
    public Country save(Country country) {
        return countryJpaRepo.save(country);
    }

    @Override
    public Optional<Country> findById(Integer countryId) {
        return countryJpaRepo.findById(countryId);
    }

    @Override
    public Page<Country> findAll(Pageable pageable) {
        return countryJpaRepo.findAll(pageable);
    }

    @Override
    public void deleteById(Integer countryId) {
        countryJpaRepo.deleteById(countryId);
    }

    @Override
    public boolean existsByIso(String iso) {
        return countryJpaRepo.existsByIso(iso);
    }
}