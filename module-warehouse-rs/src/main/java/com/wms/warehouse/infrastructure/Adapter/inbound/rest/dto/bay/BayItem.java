package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.bay;


import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BayItem {
    @NotNull(message = "rowId cannot be null")
    private Long rowId;

    @NotNull(message = "levelQtyPerBay cannot be null")
    @Min(1)
    private Long levelQtyPerBay;

    @NotNull(message = "bayQuantity cannot be null")
    @Min(1)
    private Long bayQuantity;


}
