package com.wms.setup.infrastructure.adapter.outbound.persistence.rawmaterial.repo;

import com.wms.setup.infrastructure.adapter.outbound.persistence.rawmaterial.entity.RawMaterialEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface RawMaterialJpaRepo extends JpaRepository<RawMaterialEntity, Long> {

    boolean existsByMaterialCode(String materialCode);

    @Query("""
        SELECT r FROM RawMaterialEntity r
        WHERE LOWER(r.materialCode) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
           OR LOWER(r.materialName) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
    """)
    Page<RawMaterialEntity> search(@Param("searchTerm") String searchTerm, Pageable pageable);
}