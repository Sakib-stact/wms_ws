package com.wms.setup.infrastructure.adapter.outbound.persistence.company.repo;

import com.wms.setup.infrastructure.adapter.outbound.persistence.company.entity.CompanyEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyJpaRepository extends JpaRepository<CompanyEntity, Long> {

    @Query("""
            select d from CompanyEntity d
            where lower(d.companyCode) like lower(concat('%', :q, '%'))
               or lower(d.companyName) like lower(concat('%', :q, '%'))
            """)
    Page<CompanyEntity> search(@Param("q") String q, Pageable pageable);

    boolean existsByCompanyCode(String companyCode);

    boolean existsByCompanyName(String companyName);

}
