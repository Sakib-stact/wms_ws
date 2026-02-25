package com.wms.user.application.port.out;

import com.wms.user.infrastructure.adapter.outbound.persistence.designation.entity.DesignationEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface DesignationRepositoryPort {

    DesignationEntity save(DesignationEntity entity);

    Optional<DesignationEntity> findById(Long id);

    Optional<DesignationEntity> findByDesigCode(String desigCode);

    boolean existsByDesigCode(String desigCode);

    boolean existsByDesigName(String desigName);

    boolean existsById(Long id);

    Page<DesignationEntity> findAll(Pageable pageable);

    Page<DesignationEntity> search(String searchTerm, Pageable pageable);

    void delete(DesignationEntity entity);

    void deleteById(Long id);


}