package com.wms.warehouse.infrastructure.adapter.inbound.rest.mapper;

import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.bay.BayResponse;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.level.LevelResponse;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bay.entitys.BayEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bayLevel.entitys.LevelEntity;

//
//
import com.wms.warehouse.domain.model.Level;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface LevelMapper {
    @Mapping(target = "levelId", ignore = true)
    @Mapping(target = "bay.id", source = "bayId")
    LevelEntity toEntity(Level level);

    @Mapping(source = "bay.id", target = "bayId")
    LevelResponse toResponse(LevelEntity entity);

    @Mapping(source = "bay.id", target = "bayId")
    Level toDomain(LevelEntity entity);
}


//public class LevelMapper {
//
//    public static LevelEntity toEntity(Level level) {
//        if (level == null) return null;
//
//        LevelEntity entity = new LevelEntity();
//        entity.setLevelId(level.getLevelId());
//        entity.setLevelName(level.getLevelName());
//
//        BayEntity bay = new BayEntity();
//        bay.setId(level.getBayId());
//        entity.setBay(bay);
//
//        return entity;
//    }
//
//    public static Level toDomain(LevelEntity entity) {
//        if (entity == null) return null;
//
//        Level level = new Level();
//        level.setLevelId(entity.getLevelId());
//        level.setLevelName(entity.getLevelName());
//
//        if (entity.getBay() != null) {
//            level.setBayId(entity.getBay().getId());
//        }
//
//        return level;
//    }
