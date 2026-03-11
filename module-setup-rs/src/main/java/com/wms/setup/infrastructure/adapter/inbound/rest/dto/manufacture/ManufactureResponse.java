package com.wms.setup.infrastructure.adapter.inbound.rest.dto.manufacture;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class ManufactureResponse {

    private Integer mfId;
    private String mfCode;
    private String mfName;
    private Integer countryId;
    private String countryName;

    private String contactPerson;
    private String contactNumber;
    private String emailAddress;
    private String manufacturerAddress;

    private Long entryBy;
    private Instant createdAt;
}
