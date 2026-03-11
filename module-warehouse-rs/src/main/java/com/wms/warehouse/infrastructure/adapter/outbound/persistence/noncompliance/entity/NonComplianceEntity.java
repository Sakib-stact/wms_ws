package com.wms.warehouse.infrastructure.adapter.outbound.persistence.noncompliance.entity;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.noncompliance.enums.NonComplianceStatus;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.requisition.entity.RequisitionEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.time.LocalDate;

@Entity
@Table(name = "TR_NON_COMPLIANCE",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "UK_TR_NON_COMPLIANCE_CODE",
                        columnNames = "NC_CODE"
                )
        })
@SQLDelete(sql = "UPDATE TR_NON_COMPLIANCE SET is_active = 0 WHERE NC_ID = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NonComplianceEntity extends AuditableJpaEntity {

    @Id
    @Column(name = "NC_ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_NON_COMPLIANCE_ID")
    @SequenceGenerator(
            name = "SEQ_NON_COMPLIANCE_ID",
            sequenceName = "SEQ_NON_COMPLIANCE",
            allocationSize = 1
    )
    private Long ncId;

    @Column(name = "NC_CODE", length = 15, nullable = false)
    private String ncCode;

    @Column(name = "NC_FROM", length = 100)
    private String ncFrom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "REQ_ID", nullable = false)
    private RequisitionEntity requisition;

    @Column(name = "MANUFACTURE_ID")
    private Long manufactureId;

    @Column(name = "MATERIAL_ID")
    private Long materialId;

    @Column(name = "UOM_ID")
    private Integer uomId;

    @Column(name = "TOTAL_CONTAINER")
    private Integer totalContainer;

    @Column(name = "WEIGHT_PER_CONTAINER")
    private Double weightPerContainer;

    @Column(name = "TOTAL_WEIGHT")
    private Double totalWeight;

    @Column(name = "QC_DATE")
    private LocalDate qcDate;

    @Column(name = "NC_TYPE", length = 20)
    private String ncType;

    @Column(name = "DESCRIPTION", length = 500)
    private String description;

    @Column(name = "INSPECT_BY_ID")
    private Long inspectById;

//    @Column(name = "STATUS")
//    private Integer status;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS")
    private NonComplianceStatus status;
}