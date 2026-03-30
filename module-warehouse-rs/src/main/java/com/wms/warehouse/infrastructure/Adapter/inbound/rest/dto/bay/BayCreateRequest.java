package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.bay;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BayCreateRequest {
    private List<BayItem> bays;
}
