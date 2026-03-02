package com.wms.setup.infrastructure.adapter.outbound.persistence.uom.repo;

import com.wms.setup.infrastructure.adapter.outbound.persistence.uom.entity.UomEntity;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

@Repository
public interface UomJpaRepo extends JpaRepository<UomEntity, Integer> {

    boolean existsByUomCode(String uomCode);

    @Query("""
           SELECT u FROM UomEntity u
           WHERE LOWER(u.uomCode) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
              OR LOWER(u.uomName) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
              OR LOWER(u.uomShortCode) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
           """)
    Page<UomEntity> search(String searchTerm, Pageable pageable);
}