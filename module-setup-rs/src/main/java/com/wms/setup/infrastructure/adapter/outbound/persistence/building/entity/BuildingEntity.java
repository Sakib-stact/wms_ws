package com.wms.setup.infrastructure.adapter.outbound.persistence.building.entity;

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
@Table(name = "setup_building")
public class BuildingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "building_id", nullable = false)
    private Long id;

    @Column(name = "building_code", nullable = false, unique = true, length = 10)
    private String buildingCode;

    @Column(name = "building_name", nullable = false, length = 150)
    private String buildingName;

        @Column(name = "is_active", nullable = false)
    private int isActive;


//    @Enumerated(EnumType.STRING)
//    @Column(name = "is_active", nullable = false)
//    private EnumIsActive isActive;
//
//    public enum EnumIsActive {
//        ACTIVE,
//        INACTIVE
//    }
}
