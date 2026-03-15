package com.wms.warehouse.infrastructure.adapter.outbound.persistence.bay.entitys;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(
        name = "setup_bay",
        indexes = {
                @Index(name = "idx_setup_bay_id", columnList = "bay_id"),
                @Index(name = "idx_setup_bay_baycode", columnList = "bay_code")
        }
)
@SQLDelete(sql = "UPDATE setup_bay SET is_active = 0 WHERE bay_id = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
public class BayEntity extends AuditableJpaEntity {

    @Id
    @Column(name = "bay_id", nullable = false, length = 14)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_BAY_ID")
    @SequenceGenerator(name = "SEQ_BAY_ID", sequenceName = "SEQ_BAY_SETUP", allocationSize = 1)
    private Long id;

    @Column(name = "bay_code", length = 50)
    private String bayCode;

    @Column(name = "bay_name", length = 100)
    private String bayName;

    @Column(name = "bay_height_meter")
    private Double bayHeightInMeter;

    @Column(name = "bay_width_meter")
    private Double bayWidthInMeter;

    private long rowId;

}