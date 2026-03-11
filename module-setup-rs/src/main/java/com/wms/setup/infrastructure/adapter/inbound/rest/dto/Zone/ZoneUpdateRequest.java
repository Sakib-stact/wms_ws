package com.wms.setup.infrastructure.adapter.inbound.rest.dto.Zone;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ZoneUpdateRequest {

    @NotNull(message = "Room id is required")
    private Long roomId;

    @NotNull(message = "Zone id is required")
    private Long zoneId;
    private String zoneName;
    private String zoneCode;
    private Integer isActive;

}
