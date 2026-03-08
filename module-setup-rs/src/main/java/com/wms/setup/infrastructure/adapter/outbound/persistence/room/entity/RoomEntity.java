package com.wms.setup.infrastructure.adapter.outbound.persistence.room.entity;

import com.wms.setup.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.building.entity.BuildingEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.floor.entity.FloorEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(
        name = "setup_room",
        indexes = {
                @Index(name = "idx_setup_room_code", columnList = "room_code"),
                @Index(name = "idx_setup_room_name", columnList = "room_name"),
                @Index(name = "idx_setup_room_floor_id", columnList = "floor_id"),
                @Index(name = "idx_setup_room_active", columnList = "is_active")
        }
)
@SQLDelete(sql = "UPDATE setup_room SET is_active = 0 WHERE room_id = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
public class RoomEntity extends AuditableJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "room_id", nullable = false)
    private Long roomId;

    @Column(name = "room_code", nullable = false, unique = true, length = 10)
    private String roomCode;

    @Column(name = "room_name", nullable = false, length = 150)
    private String roomName;

    @Column(name = "room_length_in_meter")
    private Double roomLength;

    @Column(name = "room_width_in_meter")
    private Double roomWidth;

    @Column(name = "room_height_in_meter")
    private Double roomHeight;

    @Column(name = "usable_area_in_sqm")
    private Double usableArea;

    @Column(name = "number_of_zones")
    private Integer numberOfZones;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "floor_id", nullable = false)
    private FloorEntity floor;

    @ManyToOne
    @JoinColumn(name = "building_id")
    private BuildingEntity building;

}
