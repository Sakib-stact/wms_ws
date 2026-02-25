package com.wms.user.infrastructure.adapter.outbound.persistence.department.adapter;

import com.wms.user.application.port.out.DepartmentRepositoryPort;
import com.wms.user.infrastructure.adapter.outbound.persistence.department.entity.DepartmentEntity;
import com.wms.user.infrastructure.adapter.outbound.persistence.department.repo.DepartmentJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class DepartmentRepositoryAdapter implements DepartmentRepositoryPort {

    private final DepartmentJpaRepository repo;

    public DepartmentRepositoryAdapter(DepartmentJpaRepository repo) {
        this.repo = repo;
    }

    @Override
    public DepartmentEntity save(DepartmentEntity entity) {
        return repo.save(entity);
    }

    @Override
    public Optional<DepartmentEntity> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    public Page<DepartmentEntity> findAll(Pageable pageable) {
        return repo.findAll(pageable);
    }

    @Override
    public Page<DepartmentEntity> search(String q, Pageable pageable) {
        return repo.search(q == null ? "" : q, pageable);
    }

    @Override
    public void delete(DepartmentEntity entity) {
        repo.delete(entity);
    }



    @Override public boolean existsByDeptCode(String code) { return repo.existsByDeptCode(code); }

}


