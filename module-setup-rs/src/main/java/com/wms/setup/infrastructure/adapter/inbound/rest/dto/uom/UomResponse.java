package com.wms.setup.infrastructure.adapter.inbound.rest.dto.uom;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UomResponse {

    private Integer uomId;
    private String uomCode;
    private String uomName;
    private String uomShortCode;
}