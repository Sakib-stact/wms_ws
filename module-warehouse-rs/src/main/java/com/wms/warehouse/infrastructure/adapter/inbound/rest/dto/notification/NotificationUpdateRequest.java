package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.notification;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.OffsetDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NotificationUpdateRequest {

    private Long reqId;
    private Long supplierId;
    private Long manufactureId;
    private Long countryOriginId;
    private Double orderQty;
    private LocalDate orderDate;

    private OffsetDateTime expectedDeliveryDate;

    @Size(max = 1, message = "Transport type must not exceed 1 characters")
    private String transportType;

    @Size(max = 500, message = "Notification Note must not exceed 500 characters")
    private String notificationNote;

    @Size(max = 25, message = "Order number must not exceed 25 characters")
    private String orderNo;

    @Size(max = 25, message = "Invoice No must not exceed 25 characters")
    private String invoiceNo;

    @Size(max = 150, message = "Consignee Bank must not exceed 150 characters")
    private String consigneeBank;

    @Size(max = 200, message = "Bank Address must not exceed 200 characters")
    private String bankAddress;

    @Size(max = 25, message = "LC No must not exceed 25 characters")
    private String lcNo;

    private Integer totalContainer;
    private Double netWtPerContainer;
    private Double grossWtPerContainer;
    private Double totalWeight;

    private Double invoicePrice;
    private Double fobPrice;
    private Double freightCharge;
    private Double finalPrice;

    @Size(max = 150, message = "Port Of Loading must not exceed 150 characters")
    private String portOfLoading;

    @Size(max = 150, message = "Port Of Discharge must not exceed 150 characters")
    private String portOfDischarge;

    @Size(max = 20, message = "Batch No must not exceed 20 characters")
    private String batchNo;

    private LocalDate manufacturingDate;
    private LocalDate expiryDate;

    @Size(max = 20, message = "Flight No must not exceed 20 characters")
    private String flightNo;
}