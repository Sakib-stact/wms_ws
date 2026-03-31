package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.level;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LevelResponse {
    private String levelCode;
    private Long bayId;
    private String levelName;
    private int isActive;
//    level_id int(8) pk,
//    level_code varchar2(20),
//    rack_bay_id int(8) fk,
//    level_name varchar2(150),
//    is_active int(1)
}
