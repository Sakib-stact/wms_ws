package com.wms.setup.infrastructure.adapter.inbound.rest.dto.company;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CompanyUpdateRequest {

    @Size(max = 10)
    private String companyCode;

    @NotBlank(message = "Company name is required")
    @Size(max = 100)
    private String companyName;

    @Min(1900)
    @Max(2100)
    private Integer estdYear;

    @Size(max = 200)
    private String slogan;

    @Size(max = 200)
    private String address;

    @Size(max = 200)
    private String headOfficeAddress;

    @Min(0)
    @Max(1)
    private Integer isMotherCompany;

    private Long parentCompanyId;

    @Size(max = 200)
    private String companyLogo;

    @NotNull(message = "Active status is required")
    @Min(0)
    @Max(1)
    private Integer isActive;
}
