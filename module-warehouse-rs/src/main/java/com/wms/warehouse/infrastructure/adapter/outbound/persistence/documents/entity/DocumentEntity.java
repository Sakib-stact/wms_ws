package com.wms.warehouse.infrastructure.adapter.outbound.persistence.documents.entity;

//import com.wms.setup.infrastructure.adapter.outbound.persistence.doctype.entity.DocTypeEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.notification.entity.NotificationEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.requisition.entity.RequisitionEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "TR_DOCUMENTS")
@SQLDelete(sql = "UPDATE TR_DOCUMENTS SET IS_ACTIVE = 0 WHERE DOC_ID = ?")
@SQLRestriction("IS_ACTIVE = 1")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DocumentEntity extends AuditableJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_DOC_ID")
    @SequenceGenerator(
            name = "SEQ_DOC_ID",
            sequenceName = "SEQ_TR_DOCUMENTS",
            allocationSize = 1
    )
    @Column(name = "DOC_ID")
    private Integer docId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "NOTIFICATION_ID",
            foreignKey = @ForeignKey(name = "FK_DOC_NOTIFICATION")
    )
    private NotificationEntity notification;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "REQ_ID",
            foreignKey = @ForeignKey(name = "FK_DOC_REQ")
    )
    private RequisitionEntity requisition;

//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(
//            name = "DOC_TYPE_ID",
//            foreignKey = @ForeignKey(name = "FK_DOC_DOC_TYPE")
//    )
//    private DocTypeEntity docType;

    @Column(name = "doc_type_id")
    private Integer docTypeId;

    @Column(name = "MIME_TYPE", length = 30)
    private String mimeType;
}