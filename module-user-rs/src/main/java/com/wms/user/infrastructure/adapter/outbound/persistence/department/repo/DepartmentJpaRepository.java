package com.wms.user.infrastructure.adapter.outbound.persistence.department.repo;

import com.wms.user.infrastructure.adapter.outbound.persistence.department.entity.DepartmentEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DepartmentJpaRepository extends JpaRepository<DepartmentEntity, Long> {

    @Query("""
            select d from DepartmentEntity d
            where lower(d.deptCode) like lower(concat('%', :q, '%'))
               or lower(d.deptName) like lower(concat('%', :q, '%'))
            """)
    Page<DepartmentEntity> search(@Param("q") String q, Pageable pageable);

    boolean existsByDeptCode(String deptCode);
}


