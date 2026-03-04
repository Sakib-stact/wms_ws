package com.wms.setup.infrastructure.adapter.outbound.persistence.priority.entity;

import com.wms.setup.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "SETUP_PRIORITY",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "UK_SETUP_PRIORITY_CODE",
                        columnNames = "PRIORITY_CODE"
                )
        })
@SQLDelete(sql = "UPDATE SETUP_PRIORITY SET is_active = 0 WHERE PRIORITY_ID = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PriorityEntity extends AuditableJpaEntity {

    @Id
    @Column(name = "PRIORITY_ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_PRIORITY_ID")
    @SequenceGenerator(
            name = "SEQ_PRIORITY_ID",
            sequenceName = "SEQ_PRIORITY",
            allocationSize = 1
    )
    private Integer priorityId;

    @Column(name = "PRIORITY_CODE", length = 2)
    private String priorityCode;

    @Column(name = "PRIORITY_LABEL", length = 50)
    private String priorityLabel;

    @Column(name = "TYPE_CODE", length = 2)
    private String typeCode;
}