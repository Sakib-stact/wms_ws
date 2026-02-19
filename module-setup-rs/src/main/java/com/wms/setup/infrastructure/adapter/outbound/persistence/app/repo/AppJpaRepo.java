package com.wms.setup.infrastructure.adapter.outbound.persistence.app.repo;

import com.wms.setup.infrastructure.adapter.outbound.persistence.app.entity.AppEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AppJpaRepo extends JpaRepository<AppEntity, Long> {

    boolean existsByAppCode(String appCode);

    @Query("""
        SELECT a FROM AppEntity a
        WHERE LOWER(a.appCode) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
           OR LOWER(a.appLabel) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
           OR LOWER(a.targetedPlatform) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
    """)
    Page<AppEntity> search(@Param("searchTerm") String searchTerm, Pageable pageable);
}
