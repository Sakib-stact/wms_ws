package com.wms.setup.infrastructure.adapter.inbound.rest.dto.Zone;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ZoneCreateRequest {

    @NotNull(message = "Room id is required")
    private Long roomId;
    private String zoneName;
    private String zoneCode;
    private Integer numberOfRows;
}
