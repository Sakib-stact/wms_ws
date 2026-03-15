package com.wms.warehouse.infrastructure.adapter.inbound.rest.mapper;


import com.wms.warehouse.domain.model.Level;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bayLevel.entitys.LevelEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface LevelMapper {

    @Mapping(source = "rowId", target = "bay.bayId")
    LevelEntity toEntity(Level level);

    Level toDomain(LevelEntity entity);
}