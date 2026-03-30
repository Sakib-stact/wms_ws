package com.wms.warehouse.infrastructure.adapter.outbound.persistence.bayLevel.entitys;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.bay.entitys.BayEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "setup_bay_level")

@SQLDelete(sql = "UPDATE setup_bay_level SET is_active = 0 WHERE level_id = ?")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LevelEntity extends AuditableJpaEntity {

    @Id
    @Column(name = "level_id")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_LEVEL_ID")
    @SequenceGenerator(name = "SEQ_LEVEL_ID", sequenceName = "SEQ_LEVEL_SETUP", allocationSize = 1)
    private Long levelId;
    @Column(name = "level_code")
    private String levelCode;
    @Column(name = "level_name")
    private String levelName;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bay_id", nullable = false)
    private BayEntity bay;

}