package com.wms.user.infrastructure.adapter.outbound.persistence.designation.repo;

import com.wms.user.infrastructure.adapter.outbound.persistence.designation.entity.DesignationEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface DesignationJpaRepository extends JpaRepository<DesignationEntity, Long> {

    Optional<DesignationEntity> findByDesigCode(String desigCode);

    boolean existsByDesigCode(String desigCode);

    boolean existsByDesigName(String desigName);

    @Query("SELECT d FROM DesignationEntity d WHERE " +
            "LOWER(d.desigCode) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(d.desigName) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    Page<DesignationEntity> searchDesignations(@Param("searchTerm") String searchTerm, Pageable pageable);
}