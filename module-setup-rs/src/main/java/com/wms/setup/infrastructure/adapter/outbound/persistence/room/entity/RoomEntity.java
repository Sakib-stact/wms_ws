package com.wms.setup.infrastructure.adapter.outbound.persistence.room.entity;

import com.wms.setup.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(
        name = "setup_room",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_setup_room_code", columnNames = "room_code")
        },
        indexes = {
                @Index(name = "idx_setup_room_id", columnList = "room_id"),
                @Index(name = "idx_setup_room_code", columnList = "room_code"),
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
    @Column(name = "room_id", nullable = false,length = 14)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_ROOM_ID")
    @SequenceGenerator(name = "SEQ_ROOM_ID", sequenceName = "SEQ_ROOM_SETUP", allocationSize = 1)
    private Long roomId;

    @Column(name = "room_code", length = 10)
    private String roomCode;

    @Column(name = "floor_id")
    private Long floorId;

    @Column(name = "room_name", length = 150)
    private String roomName;

    @Column(name = "room_length_in_meter")
    private Double roomLengthInMeter;

    @Column(name = "room_width_in_meter")
    private Double roomWidthInMeter;

    @Column(name = "room_height_in_meter")
    private Double roomHeightInMeter;

    @Column(name = "usable_area_in_sqm")
    private Double usableAreaInSqm;


}
