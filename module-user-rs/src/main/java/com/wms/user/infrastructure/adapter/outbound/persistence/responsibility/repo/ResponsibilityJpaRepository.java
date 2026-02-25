package com.wms.user.infrastructure.adapter.outbound.persistence.responsibility.repo;

import com.wms.user.infrastructure.adapter.outbound.persistence.responsibility.entity.ResponsibilityEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ResponsibilityJpaRepository extends JpaRepository<ResponsibilityEntity, Long> {

    boolean existsByResCode(String resCode);


    boolean existsByDesignation_DesignationId(Long designationId);

    Page<ResponsibilityEntity> findByDesignation_DesignationId(Long designationId, Pageable pageable);

    @Query("""
            SELECT r FROM ResponsibilityEntity r
            WHERE LOWER(r.resCode)  LIKE LOWER(CONCAT('%', :term, '%'))
               OR LOWER(r.resTitle) LIKE LOWER(CONCAT('%', :term, '%'))
               OR LOWER(r.resDes)   LIKE LOWER(CONCAT('%', :term, '%'))
            """)
    Page<ResponsibilityEntity> search(@Param("term") String term, Pageable pageable);
}