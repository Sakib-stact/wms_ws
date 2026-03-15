package com.wms.warehouse.infrastructure.adapter.outbound.persistence.bayLevel.adapter;

import com.wms.warehouse.domain.model.Level;
import com.wms.warehouse.domain.port.outbound.LevelRepoPort;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.mapper.LevelMapper;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bayLevel.entitys.LevelEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bayLevel.repo.LevelJpaRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.List;

@Component
@RequiredArgsConstructor
public class LevelParsistenceAdapter implements LevelRepoPort {
    private final LevelJpaRepo levelJpaRepo;

    private LevelMapper levelMapper;

    @Override
    public Level save(Level level) {
        LevelEntity levelEntity= levelMapper.toEntity(level);
        Level lvl= levelMapper.toDomain(levelJpaRepo.save(levelEntity));
        return lvl;
    }
}
