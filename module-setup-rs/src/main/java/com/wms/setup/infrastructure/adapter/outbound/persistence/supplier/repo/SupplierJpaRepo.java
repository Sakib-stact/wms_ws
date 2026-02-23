package com.wms.setup.infrastructure.adapter.outbound.persistence.supplier.repo;

import com.wms.setup.infrastructure.adapter.outbound.persistence.supplier.entity.SupplierEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
public interface SupplierJpaRepo extends JpaRepository<SupplierEntity, Integer> {

    boolean existsBySupplierCode(String supplierCode);

    @Query("""
        SELECT s FROM SupplierEntity s
        WHERE LOWER(s.supplierCode) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
           OR LOWER(s.supplierName) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
    """)
    Page<SupplierEntity> search(@Param("searchTerm") String searchTerm, Pageable pageable);
}
