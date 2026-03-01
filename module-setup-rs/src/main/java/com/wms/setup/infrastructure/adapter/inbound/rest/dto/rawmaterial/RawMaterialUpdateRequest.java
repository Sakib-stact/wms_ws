package com.wms.setup.infrastructure.adapter.inbound.rest.dto.rawmaterial;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RawMaterialUpdateRequest {

    @Size(max = 20, message = "Material code must not exceed 20 characters")
    private String materialCode;

    @Size(max = 150, message = "Material name must not exceed 150 characters")
    private String materialName;

    @Size(max = 3, message = "Material type must not exceed 3 characters")
    @Pattern(regexp = "A|E", message = "Material type must be A or E")
    private String materialType;

    @Digits(integer = 14, fraction = 4,
            message = "Minimum sample quantity must be valid (max 14 digits)")
    private Double minSampleQty;

    private Integer uomId;

    @Digits(integer = 10, fraction = 4,
            message = "Re-test period must be valid (max 10 digits)")
    private Double reTestPeriod;

    @Size(max = 2, message = "Period identifier must not exceed 2 characters")
    @Pattern(regexp = "Y|M|W|D",
            message = "Period identifier must be Y, M, W or D")
    private String periodIdentifier;

    @Digits(integer = 14, fraction = 4,
            message = "Low stock alert quantity must be valid (max 14 digits)")
    private Double lowStockAlertQty;

    @Size(max = 20, message = "Pack size must not exceed 20 characters")
    private String packSize;
}