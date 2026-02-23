package com.wms.setup.infrastructure.adapter.inbound.rest.dto.supplier;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SupplierResponse {

    private Integer supplierId;
    private String supplierCode;
    private String supplierName;
    private Integer countryId;
    private String countryName;
}
