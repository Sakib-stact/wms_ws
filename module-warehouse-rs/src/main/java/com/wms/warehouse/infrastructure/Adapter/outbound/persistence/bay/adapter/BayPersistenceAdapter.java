package com.wms.warehouse.infrastructure.adapter.outbound.persistence.bay.adapter;

import com.wms.warehouse.domain.model.Bay;
import com.wms.warehouse.domain.port.outbound.BayRepoPort;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.mapper.BayMapper;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bay.entitys.BayEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bay.repo.BayJpaRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Transactional
public class BayPersistenceAdapter implements BayRepoPort {

    private final BayJpaRepo bayJpaRepo;
    private final BayMapper bayMapper;

    @Override
    public Bay save(Bay bay) {
        BayEntity bayEntity = bayMapper.toEntity(bay);
        System.out.println("bayEntity : "+ bayEntity.getId()+"created :"+bayEntity.getCreatedAt()+", ::"+bayEntity);
        if(bay.getId()!=0){
            bayEntity.setId(bay.getId());
        }
        System.out.println("bayEntity : "+ bayEntity.getId()+"created :"+bayEntity.getCreatedAt()+", ::"+bayEntity);
        return bayMapper.toDomain(bayJpaRepo.save(bayEntity));
    }

    @Override
    public BayEntity findBay(long bayId) {
        return bayJpaRepo.findById(bayId).get();
    }

    @Override
    public String getRowCode(long rowId) {
        return bayJpaRepo.findRowCode(rowId);
    }

    @Override
    public List<BayEntity> findByRowIdOrderByIdAsc(Long rowId) {
        return bayJpaRepo.findByRowIdOrderByIdAsc(rowId);
    }

    @Override
    public void delete(BayEntity bay) {
        bayJpaRepo.delete(bay);
    }

}
