package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.notification;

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
public class NotificationResponse {

    private Long notificationId;

    private Long reqId;
    private Long supplierId;
    private Long manufactureId;
    private Long countryOriginId;

    private Double orderQty;
    private LocalDate orderDate;
    private OffsetDateTime expectedDeliveryDate;
    private String transportType;
    private String notificationNote;
    private String orderNo;
    private String invoiceNo;

    private String consigneeBank;
    private String bankAddress;
    private String lcNo;

    private Integer totalContainer;
    private Double netWtPerContainer;
    private Double grossWtPerContainer;
    private Double totalWeight;

    private Double invoicePrice;
    private Double fobPrice;
    private Double freightCharge;
    private Double finalPrice;

    private String portOfLoading;
    private String portOfDischarge;
    private String batchNo;

    private LocalDate manufacturingDate;
    private LocalDate expiryDate;

    private String flightNo;
}
