package com.wms.setup.infrastructure.adapter.outbound.persistence.priority.repo;

import com.wms.setup.infrastructure.adapter.outbound.persistence.priority.entity.PriorityEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface PriorityJpaRepo extends JpaRepository<PriorityEntity, Integer> {

    boolean existsByPriorityCode(String priorityCode);

    @Query("""
        SELECT p FROM PriorityEntity p
        WHERE LOWER(p.priorityCode) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
           OR LOWER(p.priorityLabel) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
    """)
    Page<PriorityEntity> search(@Param("searchTerm") String searchTerm, Pageable pageable);
}
