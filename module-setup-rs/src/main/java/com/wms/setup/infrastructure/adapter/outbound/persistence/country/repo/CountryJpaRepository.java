package com.wms.setup.infrastructure.adapter.outbound.persistence.country.repo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.wms.setup.infrastructure.adapter.outbound.persistence.country.entity.Country;

@Repository
public interface CountryJpaRepository extends JpaRepository<Country, Integer> {

    boolean existsByIso(String iso);

    @Query("""
    SELECT c FROM Country c
    WHERE LOWER(c.countryName) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
       OR LOWER(c.niceName) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
       OR LOWER(c.iso) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
       OR LOWER(c.iso3) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
""")
    Page<Country> search(@Param("searchTerm") String searchTerm, Pageable pageable);
}
