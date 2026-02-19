package com.wms.setup.application.port.out;

import com.wms.setup.infrastructure.adapter.outbound.persistence.company.entity.CompanyEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface CompanyRepositoryPort {

    CompanyEntity save(CompanyEntity entity);

    Optional<CompanyEntity> findById(Long id);

    Page<CompanyEntity> findAll(Pageable pageable);

    Page<CompanyEntity> search(String q, Pageable pageable);

    void delete(CompanyEntity entity);

    boolean existsByCompanyCode(String companyCode);

    boolean existsByCompanyName(String companyName);

}
