package com.wms.setup.infrastructure.adapter.outbound.persistence.doctype.entity;

import com.wms.setup.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "SETUP_DOCTYPE",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "UK_SETUP_DOCTYPE_CODE",
                        columnNames = "DOC_TYPE_CODE"
                )
        })
@SQLDelete(sql = "UPDATE SETUP_DOCTYPE SET is_active = 0 WHERE DOC_TYPE_ID = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DocTypeEntity extends AuditableJpaEntity {

    @Id
    @Column(name = "DOC_TYPE_ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_DOC_TYPE_ID")
    @SequenceGenerator(
            name = "SEQ_DOC_TYPE_ID",
            sequenceName = "SEQ_DOC_TYPE",
            allocationSize = 1
    )
    private Integer docTypeId;

    @Column(name = "DOC_TYPE_CODE", length = 10)
    private String docTypeCode;

    @Column(name = "DOC_TYPE_LABEL", length = 150)
    private String docTypeLabel;
}