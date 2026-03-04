package com.wms.setup.infrastructure.adapter.outbound.persistence.rcvparam.repo;

import com.wms.setup.infrastructure.adapter.outbound.persistence.rcvparam.entity.RcvParamEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
public interface RcvParamJpaRepo extends JpaRepository<RcvParamEntity, Integer> {

    boolean existsByParamCode(String paramCode);

    @Query("""
        SELECT r FROM RcvParamEntity r
        WHERE LOWER(r.paramCode) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
           OR LOWER(r.paramLabel) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
    """)
    Page<RcvParamEntity> search(@Param("searchTerm") String searchTerm, Pageable pageable);
}