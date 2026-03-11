package com.wms.setup.infrastructure.adapter.inbound.rest.dto.supplier;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class SupplierResponse {

    private Integer supplierId;
    private String supplierCode;
    private String supplierName;
    private Integer countryId;
    private String countryName;

    private String contactPerson;
    private String contactNumber;
    private String emailAddress;
    private String supplierAddress;

    // audit fields from AuditableJpaEntity
    private Long entryBy;
    private Instant createdAt;
}
