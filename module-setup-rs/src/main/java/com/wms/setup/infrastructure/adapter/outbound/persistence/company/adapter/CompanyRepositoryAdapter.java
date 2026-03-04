package com.wms.setup.infrastructure.adapter.outbound.persistence.company.adapter;

import com.wms.setup.application.port.out.CompanyRepositoryPort;
import com.wms.setup.infrastructure.adapter.outbound.persistence.company.entity.CompanyEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.company.repo.CompanyJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CompanyRepositoryAdapter implements CompanyRepositoryPort {

    private final CompanyJpaRepository repo;

    @Override
    public CompanyEntity save(CompanyEntity entity) {
        return repo.save(entity);
    }

    @Override
    public Optional<CompanyEntity> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    public Page<CompanyEntity> findAll(Pageable pageable) {
        return repo.findAll(pageable);
    }

    @Override
    public Page<CompanyEntity> search(String q, Pageable pageable) {
        return repo.search(q == null ? "" : q, pageable);
    }

    @Override
    public void delete(CompanyEntity entity) {
        repo.delete(entity);
    }

    @Override
    public boolean existsByCompanyCode(String companyCode) {
        return repo.existsByCompanyCode(companyCode);
    }

    @Override
    public boolean existsByCompanyName(String companyName) {
        return repo.existsByCompanyName(companyName);
    }

}

