package com.wms.setup.infrastructure.adapter.outbound.persistence.floor.entity;

import com.wms.setup.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.building.entity.BuildingEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "setup_floor")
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

    @ManyToOne
    @JoinColumn(name = "building_id", nullable = false)
    private BuildingEntity building;
}
