package com.wms.setup.infrastructure.adapter.outbound.persistence.floor.entity;

import com.wms.setup.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.building.entity.BuildingEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "setup_floor",
indexes = {
        @Index(name = "idx_setup_floor_code", columnList = "floor_code"),
        @Index(name = "idx_setup_floor_name", columnList = "floor_name"),
        @Index(name = "idx_setup_floor_active", columnList = "is_active"),
        @Index(name = "idx_setup_floor_building_id", columnList = "building_id")
})
@SQLDelete(sql = "UPDATE setup_floor SET is_active = 0 WHERE floor_id = ?")
@SQLRestriction("is_active = 1")


public class FloorEntity extends AuditableJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "floor_id", nullable = false)
    private Long floorId;

    @Column(name = "floor_code", nullable = false, unique = true, length = 10)
    private String floorCode;

    @Column(name = "floor_name", nullable = false, length = 150)
    private String floorName;

    @Column(name = "floor_length_in_meter")
    private double floorLength;

    @Column(name = "floor_width_in_meter")
    private double floorWidth;

    @Column(name = "floor_height_in_meter")
    private double floorHeight;

    @Column(name = "usable_area_in_sqm")
    private double floorArea;

    @Column(name = "number_of_rooms")
    private Integer numberOfRooms;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "building_id", nullable = false)
    private BuildingEntity building;
}

