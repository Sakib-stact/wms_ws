package com.wms.setup.infrastructure.adapter.inbound.rest.dto.Zone;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ZoneResponse {

    private Long zoneId;
    private String zoneName;
    private String zoneCode;
    private Long roomId;
    private String roomCode;
    private String roomName;
    private Integer isActive;
}
