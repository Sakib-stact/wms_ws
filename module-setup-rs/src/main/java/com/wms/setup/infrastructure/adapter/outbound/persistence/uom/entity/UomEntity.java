package com.wms.setup.infrastructure.adapter.outbound.persistence.uom.entity;

import com.wms.setup.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "SETUP_UOM",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "UK_SETUP_UOM_CODE",
                        columnNames = "UOM_CODE"
                )
        })
@SQLDelete(sql = "UPDATE SETUP_UOM SET is_active = 0 WHERE UOM_ID = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UomEntity extends AuditableJpaEntity {

    @Id
    @Column(name = "UOM_ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_UOM_ID")
    @SequenceGenerator(
            name = "SEQ_UOM_ID",
            sequenceName = "SEQ_UOM",
            allocationSize = 1
    )
    private Integer uomId;

    @Column(name = "UOM_CODE", length = 10)
    private String uomCode;

    @Column(name = "UOM_NAME", length = 50)
    private String uomName;

    @Column(name = "UOM_SHORT_CODE", length = 10)
    private String uomShortCode;

    @Column(name = "IS_ACTIVE")
    private Integer isActive;
}