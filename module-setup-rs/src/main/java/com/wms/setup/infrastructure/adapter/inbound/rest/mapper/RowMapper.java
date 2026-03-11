package com.wms.setup.infrastructure.adapter.inbound.rest.mapper;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.row.RowCreateRequest;
import com.wms.setup.infrastructure.adapter.inbound.rest.dto.row.RowResponse;
import com.wms.setup.infrastructure.adapter.outbound.persistence.row.entity.RowEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface RowMapper {

    @Mapping( target = "rowId", ignore = true)
    RowEntity toEntity(RowCreateRequest request);

    @Mapping( target = "zoneId", source = "zone.zoneId")
    @Mapping( target = "zoneCode", source = "zone.zoneCode")
    @Mapping( target = "zoneName", source = "zone.zoneName")
    RowResponse toResponse(RowEntity entity);

    @Mapping( target = "zone", ignore = true)
    @Mapping(target = "rowId", ignore = true)
    @Mapping(target = "rowCode", ignore = true)
    void updateEntity(RowCreateRequest request,@MappingTarget RowEntity entity);

}
