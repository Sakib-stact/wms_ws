package com.wms.warehouse.infrastructure.adapter.outbound.persistence.notification.entity;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Table(name = "TR_NOTIFICATION")
@SQLDelete(sql = "UPDATE TR_NOTIFICATION SET is_active = 0 WHERE notification_id = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NotificationEntity extends AuditableJpaEntity {

    @Id
    @Column(name = "NOTIFICATION_ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_NOTIFICATION_ID")
    @SequenceGenerator(
            name = "SEQ_NOTIFICATION_ID",
            sequenceName = "SEQ_TR_NOTIFICATION",
            allocationSize = 1
    )
    private Long notificationId;

    @Column(name = "REQ_ID")
    private Integer reqId;

    @Column(name = "SUPPLIER_ID")
    private Integer supplierId;

    @Column(name = "MANUFACTURE_ID")
    private Integer manufactureId;

    @Column(name = "ORDER_QTY")
    private Double orderQty;

    @Column(name = "ORDER_DATE")
    private LocalDate orderDate;

    @Column(name = "EXPECTED_DELIVERY_DATE")
    private OffsetDateTime expectedDeliveryDate; // UTC time

    @Column(name = "TRANSPORT_TYPE", length = 1)
    private String transportType; // A=Air, S=Ship, R=Road

    @Column(name = "NOTIFICATION_NOTE", length = 500)
    private String notificationNote;

    @Column(name = "ORDER_NO", length = 25)
    private String orderNo;

    @Column(name = "COUNTRY_ORIGIN_ID")
    private Integer countryOriginId;

    @Column(name = "INVOICE_NO", length = 25)
    private String invoiceNo;

    @Column(name = "CONSIGNEE_BANK", length = 150)
    private String consigneeBank;

    @Column(name = "BANK_ADDRESS", length = 200)
    private String bankAddress;

    @Column(name = "LC_NO", length = 25)
    private String lcNo;

    @Column(name = "TOTAL_CONTAINER")
    private Integer totalContainer;

    @Column(name = "NET_WT_PER_CONTAINER")
    private Double netWtPerContainer;

    @Column(name = "GROSS_WT_PER_CONTAINER")
    private Double grossWtPerContainer;

    @Column(name = "TOTAL_WEIGHT")
    private Double totalWeight;

    @Column(name = "INVOICE_PRICE")
    private Double invoicePrice;

    @Column(name = "FOB_PRICE")
    private Double fobPrice;

    @Column(name = "FREIGHT_CHARGE")
    private Double freightCharge;

    @Column(name = "FINAL_PRICE")
    private Double finalPrice;

    @Column(name = "PORT_OF_LOADING", length = 150)
    private String portOfLoading;

    @Column(name = "PORT_OF_DISCHARGE", length = 150)
    private String portOfDischarge;

    @Column(name = "BATCH_NO", length = 20)
    private String batchNo;

    @Column(name = "MFG_DT")
    private LocalDate manufacturingDate;

    @Column(name = "EXP_DT")
    private LocalDate expiryDate;

    @Column(name = "FLIGHT_NO", length = 20)
    private String flightNo;
}