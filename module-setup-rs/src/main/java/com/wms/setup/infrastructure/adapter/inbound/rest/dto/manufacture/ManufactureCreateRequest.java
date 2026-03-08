package com.wms.setup.infrastructure.adapter.inbound.rest.dto.manufacture;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ManufactureCreateRequest {

    @NotBlank(message = "Manufacture code is required")
    @Size(max = 10, message = "Manufacture code must not exceed 10 characters")
    private String mfCode;

    @Size(max = 150, message = "Manufacture name must not exceed 150 characters")
    private String mfName;

    private Integer countryId;

    private String contactPerson;
    private String contactNumber;
    private String emailAddress;
    private String manufacturerAddress;
}