package com.wms.setup.infrastructure.adapter.inbound.rest.dto.company;

import lombok.Builder;
import lombok.Getter;

import java.time.Instant;

@Getter
@Builder
public class CompanyResponse {

    private Long companyId;
    private String companyCode;
    private String companyName;
    private Integer estdYear;
    private String slogan;
    private String address;
    private String headOfficeAddress;
    private Integer isMotherCompany;
    private Long parentCompanyId;
    private String companyLogo;
    private Integer isActive;

    private Long entryBy;
    private Instant createdAt;
    private Long updateBy;
    private Instant updatedAt;
}
