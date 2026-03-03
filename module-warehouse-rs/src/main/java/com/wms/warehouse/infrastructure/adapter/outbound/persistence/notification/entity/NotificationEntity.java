package com.wms.warehouse.infrastructure.adapter.outbound.persistence.notification.entity;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.requisition.entity.RequisitionEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Table(name = "TR_NOTIFICATION")
@SQLDelete(sql = "UPDATE TR_NOTIFICATION SET IS_ACTIVE = 0 WHERE NOTIFICATION_ID = ?")
@SQLRestriction("IS_ACTIVE = 1")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NotificationEntity extends AuditableJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_NOTIFICATION_ID")
    @SequenceGenerator(
            name = "SEQ_NOTIFICATION_ID",
            sequenceName = "SEQ_TR_NOTIFICATION",
            allocationSize = 1
    )
    @Column(name = "NOTIFICATION_ID", nullable = false)
    private Long notificationId;

//    @Column(name = "REQ_ID")
//    private Long reqId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "REQ_ID",
            nullable = false,
            foreignKey = @ForeignKey(name = "FK_REQ_STATUS_REQ")
    )
    private RequisitionEntity requisition;

    @Column(name = "SUPPLIER_ID")
    private Long supplierId;

    @Column(name = "MANUFACTURE_ID")
    private Long manufactureId;

    @Column(name = "COUNTRY_ORIGIN_ID")
    private Long countryOriginId;

    // NORMAL COLUMNS

    @Column(name = "ORDER_QTY", precision = 14)
    private Double orderQty;

    @Column(name = "ORDER_DATE")
    private LocalDate orderDate;

    @Column(name = "EXPECTED_DELIVERY_DATE")
    private OffsetDateTime expectedDeliveryDate;

    @Column(name = "TRANSPORT_TYPE", length = 1)
    private String transportType;

    @Column(name = "NOTIFICATION_NOTE", length = 500)
    private String notificationNote;

    @Column(name = "ORDER_NO", length = 25)
    private String orderNo;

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