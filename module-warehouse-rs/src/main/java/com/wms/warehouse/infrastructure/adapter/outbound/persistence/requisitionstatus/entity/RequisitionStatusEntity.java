package com.wms.warehouse.infrastructure.adapter.outbound.persistence.requisitionstatus.entity;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "TR_REQUISITION_STATUS")
@SQLDelete(sql = "UPDATE TR_REQUISITION_STATUS SET is_active = 0 WHERE REQ_STATUS_ID = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RequisitionStatusEntity extends AuditableJpaEntity {

    @Id
    @Column(name = "REQ_STATUS_ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_REQ_STATUS_ID")
    @SequenceGenerator(
            name = "SEQ_REQ_STATUS_ID",
            sequenceName = "SEQ_TR_REQUISITION_STATUS",
            allocationSize = 1
    )
    private Long reqStatusId;

    @Column(name = "REQ_ID", length = 14)
    private Integer reqId;

    @Column(name = "STATUS", length = 2)
    private Integer status;
}

