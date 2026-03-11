package com.wms.setup.application.port.out;

import com.wms.setup.infrastructure.adapter.outbound.persistence.rcvparam.entity.RcvParamEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface RcvParamRepoPort {

    RcvParamEntity save(RcvParamEntity entity);

    Optional<RcvParamEntity> findById(Integer paramId);

    Page<RcvParamEntity> findAll(Pageable pageable);

    Page<RcvParamEntity> search(String searchTerm, Pageable pageable);

    void deleteById(Integer paramId);

    boolean existsByParamCode(String paramCode);
}