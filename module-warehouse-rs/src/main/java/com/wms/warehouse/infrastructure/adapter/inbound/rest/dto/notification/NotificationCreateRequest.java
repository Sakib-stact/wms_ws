package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.notification;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.time.OffsetDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NotificationCreateRequest {

    @NotNull(message = "Req ID is required")
    private Long reqId;

    @NotNull(message = "Supplier ID is required")
    private Long supplierId;

    @NotNull(message = "Manufacture ID is required")
    private Long manufactureId;

    @NotNull(message = "Country Origin ID is required")
    private Long countryOriginId;

    @NotNull(message = "Order quantity is required")
    private Double orderQty;

    @NotNull(message = "Order date is required")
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