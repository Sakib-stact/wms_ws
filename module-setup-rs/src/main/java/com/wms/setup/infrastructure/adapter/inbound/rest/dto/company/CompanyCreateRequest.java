package com.wms.setup.infrastructure.adapter.inbound.rest.dto.company;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CompanyCreateRequest {

    @NotBlank(message = "Company name is required")
    @Size(max = 100, message = "Company name must not exceed 100 characters")
    private String companyName;

    @NotBlank(message = "Company code is required")
    @Size(max = 10, message = "Company code must not exceed 10 characters")
    private String companyCode;

    @Min(value = 1900, message = "Established year must be valid")
    @Max(value = 2100, message = "Established year must be valid")
    private Integer estdYear;

    @Size(max = 200)
    private String slogan;

    @Size(max = 200)
    private String address;

    @Size(max = 200)
    private String headOfficeAddress;

    @NotNull(message = "Mother company flag is required")
    @Min(0)
    @Max(1)
    private Integer isMotherCompany;

    private Long parentCompanyId;

    @Size(max = 200)
    private String companyLogo;
}