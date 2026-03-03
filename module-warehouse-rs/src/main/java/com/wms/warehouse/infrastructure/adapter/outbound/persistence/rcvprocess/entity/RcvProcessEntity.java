package com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvprocess.entity;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.requisition.entity.RequisitionEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.noncompliance.entity.NonComplianceEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.notification.entity.NotificationEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "TR_RCV_PROCESS")
@SQLDelete(sql = "UPDATE TR_RCV_PROCESS SET is_active = 0 WHERE PROCESS_ID = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RcvProcessEntity extends AuditableJpaEntity {

    @Id
    @Column(name = "PROCESS_ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_RCV_PROCESS_ID")
    @SequenceGenerator(
            name = "SEQ_RCV_PROCESS_ID",
            sequenceName = "SEQ_RCV_PROCESS",
            allocationSize = 1
    )
    private Long processId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "REQ_ID",
            nullable = false,
            foreignKey = @ForeignKey(name = "FK_RCV_PROCESS_REQ")
    )
    private RequisitionEntity requisition;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "NC_ID",
            foreignKey = @ForeignKey(name = "FK_RCV_PROCESS_NC")
    )
    private NonComplianceEntity nonCompliance;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "NOTIFICATION_ID",
            foreignKey = @ForeignKey(name = "FK_RCV_PROCESS_NOTIFICATION")
    )
    private NotificationEntity notification;

    @Column(name = "STEP_NO", precision = 2)
    private Integer stepNo;

    @Column(name = "IS_PASSED", precision = 1)
    private Integer isPassed;

    @Column(name = "IS_SEND_TO_NCZ", precision = 1)
    private Integer isSendToNcz;
}
