package com.wms.user.application.port.out;

import com.wms.user.infrastructure.adapter.outbound.persistence.department.entity.DepartmentEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface DepartmentRepositoryPort {
    DepartmentEntity save(DepartmentEntity entity);
    Optional<DepartmentEntity> findById(Long id);
    Page<DepartmentEntity> findAll(Pageable pageable);
    Page<DepartmentEntity> search(String q, Pageable pageable);
    void delete(DepartmentEntity entity);


    boolean existsByDeptCode(String deptCode);

}


