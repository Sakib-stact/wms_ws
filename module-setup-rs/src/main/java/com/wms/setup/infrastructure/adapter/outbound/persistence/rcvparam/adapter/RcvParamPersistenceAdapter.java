package com.wms.setup.infrastructure.adapter.outbound.persistence.rcvparam.adapter;

import com.wms.setup.application.port.out.RcvParamRepoPort;
import com.wms.setup.infrastructure.adapter.outbound.persistence.rcvparam.entity.RcvParamEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.rcvparam.repo.RcvParamJpaRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class RcvParamPersistenceAdapter implements RcvParamRepoPort {

    private final RcvParamJpaRepo jpaRepo;

    @Override
    public RcvParamEntity save(RcvParamEntity entity) {
        return jpaRepo.save(entity);
    }

    @Override
    public Optional<RcvParamEntity> findById(Integer paramId) {
        return jpaRepo.findById(paramId);
    }

    @Override
    public Page<RcvParamEntity> findAll(Pageable pageable) {
        return jpaRepo.findAll(pageable);
    }

    @Override
    public Page<RcvParamEntity> search(String searchTerm, Pageable pageable) {
        return jpaRepo.search(searchTerm, pageable);
    }

    @Override
    public void deleteById(Integer paramId) {
        jpaRepo.deleteById(paramId);
    }

    @Override
    public boolean existsByParamCode(String paramCode) {
        return jpaRepo.existsByParamCode(paramCode);
    }
}
