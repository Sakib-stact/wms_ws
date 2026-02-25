package com.wms.user.infrastructure.adapter.outbound.persistence.responsibility.adapter;

import com.wms.user.application.port.out.ResponsibilityRepositoryPort;
import com.wms.user.infrastructure.adapter.outbound.persistence.responsibility.entity.ResponsibilityEntity;
import com.wms.user.infrastructure.adapter.outbound.persistence.responsibility.repo.ResponsibilityJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ResponsibilityRepositoryAdapter implements ResponsibilityRepositoryPort {

    private final ResponsibilityJpaRepository repo;

    @Override public ResponsibilityEntity save(ResponsibilityEntity e)       { return repo.save(e); }
    @Override public Optional<ResponsibilityEntity> findById(Long id)         { return repo.findById(id); }
    @Override public boolean existsByResCode(String code)                      { return repo.existsByResCode(code); }
    @Override public boolean existsById(Long id)                               { return repo.existsById(id); }
    @Override public void delete(ResponsibilityEntity e)                       { repo.delete(e); }
    @Override public void deleteById(Long id)                                  { repo.deleteById(id); }
    @Override public Page<ResponsibilityEntity> findAll(Pageable p)            { return repo.findAll(p); }

    @Override
    public boolean existsByDesignationId(Long designationId) {
        return repo.existsByDesignation_DesignationId(designationId);
    }

    @Override
    public Page<ResponsibilityEntity> findByDesignationId(Long designationId, Pageable p) {
        return repo.findByDesignation_DesignationId(designationId, p);
    }

    @Override
    public Page<ResponsibilityEntity> search(String term, Pageable p) {
        if (term == null || term.isBlank()) return repo.findAll(p);
        return repo.search(term.trim(), p);
    }
}