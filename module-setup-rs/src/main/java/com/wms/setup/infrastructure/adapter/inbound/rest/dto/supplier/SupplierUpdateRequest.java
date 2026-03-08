package com.wms.setup.infrastructure.adapter.inbound.rest.dto.supplier;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class SupplierUpdateRequest {

    @Size(max = 200, message = "Supplier name must not exceed 200 characters")
    private String supplierName;

    private Integer countryId;

    private String contactPerson;
    private String contactNumber;
    private String emailAddress;
    private String supplierAddress;
}
