package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.bay;

import com.wms.warehouse.domain.model.Bay;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BayCreateRequest {
    @NotNull(message = "row id cannot be null")
    private long rowId;
    private List<bayItem> bays;
}
