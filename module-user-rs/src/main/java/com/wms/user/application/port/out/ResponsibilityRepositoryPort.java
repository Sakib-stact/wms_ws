package com.wms.user.application.port.out;

import com.wms.user.infrastructure.adapter.outbound.persistence.responsibility.entity.ResponsibilityEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

public interface ResponsibilityRepositoryPort {
    ResponsibilityEntity save(ResponsibilityEntity entity);
    Optional<ResponsibilityEntity> findById(Long id);
    boolean existsByResCode(String resCode);
    boolean existsById(Long id);
    boolean existsByDesignationId(Long designationId);
    Page<ResponsibilityEntity> findAll(Pageable pageable);
    Page<ResponsibilityEntity> findByDesignationId(Long designationId, Pageable pageable);
    Page<ResponsibilityEntity> search(String searchTerm, Pageable pageable);
    void delete(ResponsibilityEntity entity);
    void deleteById(Long id);
}