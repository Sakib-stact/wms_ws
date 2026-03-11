package com.wms.setup.infrastructure.adapter.outbound.persistence.rawmaterial.entity;

import com.wms.setup.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.uom.entity.UomEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "SETUP_RAW_MATERIALS",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "UK_SETUP_RAW_MATERIAL_CODE",
                        columnNames = "MATERIAL_CODE"
                )
        })
@SQLDelete(sql = "UPDATE SETUP_RAW_MATERIALS SET IS_ACTIVE = 0 WHERE MATERIAL_ID = ?")
@SQLRestriction("IS_ACTIVE = 1")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RawMaterialEntity extends AuditableJpaEntity {

    @Id
    @Column(name = "MATERIAL_ID", nullable = false, precision = 14)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_RAW_MATERIAL_ID")
    @SequenceGenerator(
            name = "SEQ_RAW_MATERIAL_ID",
            sequenceName = "SEQ_RAW_MATERIAL",
            allocationSize = 1
    )
    private Long materialId;

    @Column(name = "MATERIAL_CODE", length = 20)
    private String materialCode;

    @Column(name = "MATERIAL_NAME", length = 150)
    private String materialName;

    @Column(name = "MATERIAL_TYPE", length = 3)
    private String materialType;

    /*@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "UOM_ID",
            nullable = false,
            foreignKey = @ForeignKey(name = "FK_RAW_MATERIAL_UOM")
    )
    private UomEntity uom;*/

    @ManyToOne
    @JoinColumn(name = "sampling_uom_id")
    private UomEntity samplingUom;

    @Column(name = "SAMPLING_QTY", precision = 14)
    private Double samplingQty;

    @ManyToOne
    @JoinColumn(name = "low_stock_uom_id")
    private UomEntity lowStockUom;

    @Column(name = "LOW_STOCK_QTY", precision = 14)
    private Double lowStockQty;

    @Column(name = "RE_TEST_PERIOD", precision = 10)
    private Double reTestPeriod;

    @Column(name = "PERIOD_IDENTIFIER", length = 2)
    private String periodIdentifier;

    @Column(name = "PACK_SIZE", length = 20)
    private String packSize;

}