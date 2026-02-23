package com.wms.setup.infrastructure.adapter.inbound.rest.dto.country;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CountryUpdateRequest {

    @Size(max = 100, message = "Country name must not exceed 100 characters")
    private String countryName;

    @Size(max = 100, message = "Nice name must not exceed 100 characters")
    private String niceName;

    @Size(max = 10, message = "Phone code must not exceed 10 characters")
    private String phoneCode;

    private Integer isoNumcode;

    @Size(max = 100, message = "ISO must not exceed 100 characters")
    private String iso;

    @Size(max = 100, message = "ISO3 must not exceed 100 characters")
    private String iso3;
}