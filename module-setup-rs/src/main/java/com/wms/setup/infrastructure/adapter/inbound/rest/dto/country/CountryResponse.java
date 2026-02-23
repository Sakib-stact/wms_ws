package com.wms.setup.infrastructure.adapter.inbound.rest.dto.country;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CountryResponse {

    private Integer countryId;
    private String countryName;
    private String niceName;
    private String phoneCode;
    private Integer isoNumcode;
    private String iso;
    private String iso3;
}
