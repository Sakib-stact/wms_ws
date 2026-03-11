package com.wms.setup.infrastructure.adapter.outbound.persistence.building.entity;

import com.wms.setup.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "setup_building",
        indexes = {
                @Index(name = "idx_setup_building_name", columnList = "building_name"),
                @Index(name = "idx_setup_building_code", columnList = "building_code")
        })
@SQLDelete(sql = "UPDATE setup_building SET is_active = 0 WHERE building_id = ?")
@SQLRestriction("is_active = 1")

public class BuildingEntity extends AuditableJpaEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "building_id", nullable = false)
    private Long id;

    @Column(name = "building_code", nullable = false, unique = true, length = 10)
    private String buildingCode;

    @Column(name = "building_name", nullable = false, length = 150)
    private String buildingName;

    @Column(name = "number_of_floors", nullable = false, length = 3)
    private Integer numberOfFloors;

}
