package com.wms.setup.infrastructure.adapter.inbound.rest.dto.Zone;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ZoneItemRequest {
    private String zoneName;
    private Integer numberOfRows;
}
