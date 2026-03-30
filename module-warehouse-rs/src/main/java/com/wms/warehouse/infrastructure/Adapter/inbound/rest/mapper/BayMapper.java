package com.wms.warehouse.infrastructure.adapter.inbound.rest.mapper;

import com.wms.warehouse.domain.model.Bay;
import com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.bay.BayResponse;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bay.entitys.BayEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bayLevel.entitys.LevelEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BayMapper {


        @Mapping(target = "id", ignore = true) // DB generates this
        @Mapping(source = "byWidthInMeter", target = "bayWidthInMeter")
        BayEntity toEntity(Bay bay);

    @Mapping(source = "id", target = "bayId")
    BayResponse toResponse(BayEntity entity);

    @Mapping(source = "id", target = "id")
        Bay toDomain(BayEntity entity);

//    @Mapping(source = "levelId", target = "levelId")
//    LevelResponse toLevelResponse(LevelEntity entity);
}