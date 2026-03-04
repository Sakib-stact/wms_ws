package com.wms.setup.infrastructure.adapter.outbound.persistence.manufacture.repo;

import com.wms.setup.infrastructure.adapter.outbound.persistence.manufacture.entity.ManufactureEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ManufactureJpaRepo extends JpaRepository<ManufactureEntity, Integer> {

    boolean existsByMfCode(String mfCode);

    @Query("""
        SELECT m FROM ManufactureEntity m
        WHERE LOWER(m.mfCode) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
           OR LOWER(m.mfName) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
    """)
    Page<ManufactureEntity> search(@Param("searchTerm") String searchTerm, Pageable pageable);
}
