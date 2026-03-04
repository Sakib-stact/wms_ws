package com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvqualitybreakdown.entity;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvqualityverification.entity.RcvQualityVerificationEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "TV_RCV_QUALITY_BREAKDOWN")
@SQLDelete(sql = "UPDATE TV_RCV_QUALITY_BREAKDOWN SET is_active = 0 WHERE BREAKDOWN_ID = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RcvQualityBreakdownEntity extends AuditableJpaEntity {

    @Id
    @Column(name = "BREAKDOWN_ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_RCV_QUALITY_BREAKDOWN_ID")
    @SequenceGenerator(
            name = "SEQ_RCV_QUALITY_BREAKDOWN_ID",
            sequenceName = "SEQ_RCV_QUALITY_BREAKDOWN",
            allocationSize = 1
    )
    private Long breakdownId;

    // Same module FK
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "QUALITY_V_ID",
            nullable = false,
            foreignKey = @ForeignKey(name = "FK_RCV_QUALITY_BREAKDOWN_VER")
    )
    private RcvQualityVerificationEntity qualityVerification;

    // Different module FK
    @Column(name = "PARAM_ID", nullable = false)
    private Integer paramId;

    @Column(name = "IS_CHECKED")
    private Integer isChecked;

    @Column(name = "IS_PASSED")
    private Integer isPassed;

    @Column(name = "IS_DENT")
    private Integer isDent;

    @Column(name = "DENT_QTY")
    private Integer dentQty;

    @Column(name = "REMARKS", length = 500)
    private String remarks;
}
