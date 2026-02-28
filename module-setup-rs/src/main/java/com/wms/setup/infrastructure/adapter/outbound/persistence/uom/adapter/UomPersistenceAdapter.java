package com.wms.setup.infrastructure.adapter.outbound.persistence.uom.adapter;

import com.wms.setup.application.port.out.UomRepoPort;
import com.wms.setup.infrastructure.adapter.outbound.persistence.uom.entity.UomEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.uom.repo.UomJpaRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UomPersistenceAdapter implements UomRepoPort {

    private final UomJpaRepo jpaRepo;

    @Override
    public UomEntity save(UomEntity entity) {
        return jpaRepo.save(entity);
    }

    @Override
    public Optional<UomEntity> findById(Integer uomId) {
        return jpaRepo.findById(uomId);
    }

    @Override
    public Page<UomEntity> findAll(Pageable pageable) {
        return jpaRepo.findAll(pageable);
    }

    @Override
    public Page<UomEntity> search(String searchTerm, Pageable pageable) {
        return jpaRepo.search(searchTerm, pageable);
    }

    @Override
    public void deleteById(Integer uomId) {
        jpaRepo.deleteById(uomId);
    }

    @Override
    public boolean existsByUomCode(String uomCode) {
        return jpaRepo.existsByUomCode(uomCode);
    }
}