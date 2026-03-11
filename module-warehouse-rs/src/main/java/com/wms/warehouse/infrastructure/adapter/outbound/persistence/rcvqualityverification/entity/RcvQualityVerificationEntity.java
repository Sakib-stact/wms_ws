package com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvqualityverification.entity;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvprocess.entity.RcvProcessEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "TR_RCV_QUALITY_VERIFICATION")
@SQLDelete(sql = "UPDATE TR_RCV_QUALITY_VERIFICATION SET is_active = 0 WHERE QUALITY_V_ID = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RcvQualityVerificationEntity extends AuditableJpaEntity {

    @Id
    @Column(name = "QUALITY_V_ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_RCV_QUALITY_VER_ID")
    @SequenceGenerator(
            name = "SEQ_RCV_QUALITY_VER_ID",
            sequenceName = "SEQ_RCV_QUALITY_VER",
            allocationSize = 1
    )
    private Long qualityVId;

    // Same module
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "PROCESS_ID",
            nullable = false,
            foreignKey = @ForeignKey(name = "FK_RCV_QUALITY_VER_PROCESS")
    )
    private RcvProcessEntity process;

    // Different module
    @Column(name = "INSPECTED_BY_ID")
    private Long inspectedById;

    @Column(name = "REVIEWED_BY_ID")
    private Long reviewedById;

    @Column(name = "APPROVED_BY_ID")
    private Long approvedById;

    @Column(name = "REF_SOP_NO", length = 15)
    private String refSopNo;

    @Column(name = "REMARKS", length = 500)
    private String remarks;
}