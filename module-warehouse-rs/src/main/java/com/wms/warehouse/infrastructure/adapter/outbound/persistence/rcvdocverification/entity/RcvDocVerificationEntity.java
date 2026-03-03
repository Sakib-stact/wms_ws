package com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvdocverification.entity;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvprocess.entity.RcvProcessEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.documents.entity.DocumentEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "TR_RCV_DOC_VERIFICATION")
@SQLDelete(sql = "UPDATE TR_RCV_DOC_VERIFICATION SET is_active = 0 WHERE DOC_VERIFICATION_ID = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RcvDocVerificationEntity extends AuditableJpaEntity {

    @Id
    @Column(name = "DOC_VERIFICATION_ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_RCV_DOC_VERIFICATION_ID")
    @SequenceGenerator(
            name = "SEQ_RCV_DOC_VERIFICATION_ID",
            sequenceName = "SEQ_RCV_DOC_VERIFICATION",
            allocationSize = 1
    )
    private Long docVerificationId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "PROCESS_ID",
            nullable = false,
            foreignKey = @ForeignKey(name = "FK_RCV_DOC_VER_PROCESS")
    )
    private RcvProcessEntity process;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "DOC_ID",
            nullable = false,
            foreignKey = @ForeignKey(name = "FK_RCV_DOC_VER_DOCUMENT")
    )
    private DocumentEntity document;

    @Column(name = "doc_type_id")
    private Integer docTypeId;

    @Column(name = "IS_VIEW", precision = 1)
    private Integer isView;

    @Column(name = "IS_PASSED", precision = 1)
    private Integer isPassed;
}