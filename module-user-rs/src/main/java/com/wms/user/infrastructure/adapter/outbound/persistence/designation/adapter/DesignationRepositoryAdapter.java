package com.wms.user.infrastructure.adapter.outbound.persistence.designation.adapter;

import com.wms.user.application.port.out.DesignationRepositoryPort;
import com.wms.user.infrastructure.adapter.outbound.persistence.designation.entity.DesignationEntity;
import com.wms.user.infrastructure.adapter.outbound.persistence.designation.repo.DesignationJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class DesignationRepositoryAdapter implements DesignationRepositoryPort {

    private final DesignationJpaRepository repository;

    @Override
    public DesignationEntity save(DesignationEntity entity) {
        return repository.save(entity);
    }

    @Override
    public Optional<DesignationEntity> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Optional<DesignationEntity> findByDesigCode(String desigCode) {
        return repository.findByDesigCode(desigCode);
    }

    @Override
    public boolean existsByDesigCode(String desigCode) {
        return repository.existsByDesigCode(desigCode);
    }

    @Override
    public boolean existsByDesigName(String desigName) {
        return repository.existsByDesigName(desigName);
    }

    @Override
    public boolean existsById(Long id) {
        return repository.existsById(id);
    }

    @Override
    public Page<DesignationEntity> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    @Override
    public Page<DesignationEntity> search(String searchTerm, Pageable pageable) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return repository.findAll(pageable);
        }
        return repository.searchDesignations(searchTerm.trim(), pageable);
    }

    @Override
    public void delete(DesignationEntity entity) {
        repository.delete(entity);
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}