package com.wms.setup.infrastructure.adapter.outbound.persistence.floor.entity;

import com.wms.setup.infrastructure.adapter.outbound.persistence.building.entity.BuildingEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Setup_floor")
public class FloorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "floor_id", nullable = false)
    private Long id;
    @Column(name = "floor_code", nullable = false, unique = true)
    private String floorCode;
    @ManyToOne
    @JoinColumn(name = "building_id", nullable = false)
    private BuildingEntity building;
    @Column(name = "floor_name")
    private String floorName;
    @Column(name = "floor_length_in_meter")
    private double floorLengthInMeter;
    @Column(name = "floor_width_in_meter")
    private double floorWidthInMeter;
    @Column(name = "floor_height_in_meter")
    private double floorHeightInMeter;
    @Column(name = "usable_area_in_sqm")
    private double usableAreaInSqm;
    @Column(name = "is_active", nullable = false)
    private int isActive;


//    @Enumerated(EnumType.STRING)
//    @Column(name = "is_active", nullable = false)
//    private FloorEntity.EnumIsActive isActive;
//
//    public enum EnumIsActive {
//        ACTIVE,
//        INACTIVE
//    }
}
//    floor_id int(8) (pk),
//    floor_code varchar2(10),
//    building_id int(8) (fk from Building_Setup),
//    floor_name varchar2(150),
//    floor_length_in_meter double(12),
//    floor_width_in_meter double(12),
//    floor_height_in_meter double(12),
//    usable_area_in_sqm double(12),
//    is_active int(1) default 1

