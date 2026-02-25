package com.wms.setup.infrastructure.adapter.inbound.rest.dto.manufacture;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ManufactureResponse {

    private Integer mfId;
    private String mfCode;
    private String mfName;
    private Integer countryId;
    private String countryName;
}
