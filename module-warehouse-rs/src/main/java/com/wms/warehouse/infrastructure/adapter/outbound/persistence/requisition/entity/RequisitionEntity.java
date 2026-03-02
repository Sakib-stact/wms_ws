package com.wms.warehouse.infrastructure.adapter.outbound.persistence.requisition.entity;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.time.Instant;

@Entity
@Table(name = "TR_REQUISITION",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "UK_TR_REQUISITION_REQ_NO",
                        columnNames = "REQ_NO"
                )
        })
@SQLDelete(sql = "UPDATE TR_REQUISITION SET is_active = 0 WHERE REQ_ID = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RequisitionEntity extends AuditableJpaEntity {

    @Id
    @Column(name = "REQ_ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_REQ_ID")
    @SequenceGenerator(
            name = "SEQ_REQ_ID",
            sequenceName = "SEQ_TR_REQUISITION",
            allocationSize = 1
    )
    private Integer reqId;

    @Column(name = "REQ_NO", length = 20)
    private String reqNo;

    @Column(name = "MATERIAL_ID", length = 14)
    private Long materialId;

    @Column(name = "REQ_QTY", length = 14)
    private Double reqQty;

    @Column(name = "UOM_ID", length = 8)
    private Integer uomId;

    @Column(name = "PRIORITY_ID", length = 8)
    private Integer priorityId;

    @Column(name = "PREF_RCV_DATE")
    private Instant prefRcvDate;

    @Column(name = "PREF_MANUFACTURE_ID", length = 8)
    private Integer prefManufactureId;

    @Column(name = "PREF_COUNTRY_ID", length = 8)
    private Integer prefCountryId;

    @Column(name = "ADDITIONAL_NOTE", length = 1000)
    private String additionalNote;

    @Column(name = "LAST_STATUS", length = 2)
    private Integer lastStatus; // 1=pending,2=processing,3=order,4=shipping,5=delivered,0=canceled
}

