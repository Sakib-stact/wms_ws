package com.wms.setup.infrastructure.adapter.outbound.persistence.row.entity;

import com.wms.setup.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.zone.entity.ZoneEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(
        name = "setup_row",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_setup_row_code", columnNames = {"company_id", "row_code"})
        },
        indexes = {
                @Index(name = "idx_setup_row_id", columnList = "row_id"),
                @Index(name = "idx_setup_row_code", columnList = "row_code"),
                @Index(name = "idx_setup_row_active", columnList = "is_active")
        }
)
@SQLDelete(sql = "UPDATE setup_row SET is_active = 0 WHERE row_id = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
public class RowEntity extends AuditableJpaEntity {

    @Id
    @Column(name = "row_id", nullable = false, length = 14)
    @GeneratedValue(generator = "SEQ_ROW_ID",strategy = GenerationType.SEQUENCE )
    @SequenceGenerator(name = "SEQ_ROW_ID", sequenceName = "SEQ_ROW", allocationSize = 1)
    private Long rowId;

    @Column(name = "row_code", length = 25)
    private String rowCode;

    @Column(name = "row_name", length = 100)
    private String rowName;

    @ManyToOne
    @JoinColumn(name = "zone_id", nullable = false)
    private ZoneEntity zone;

}
