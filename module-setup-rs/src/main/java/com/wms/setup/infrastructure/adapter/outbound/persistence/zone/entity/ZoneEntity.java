package com.wms.setup.infrastructure.adapter.outbound.persistence.zone.entity;

import com.wms.setup.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.room.entity.RoomEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(
        name = "setup_zone",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_setup_zone_code", columnNames = {"company_id", "zone_code"})
        },
        indexes = {
                @Index(name = "idx_setup_zone_id", columnList = "zone_id"),
                @Index(name = "idx_setup_zone_code", columnList = "zone_code"),
                @Index(name = "idx_setup_zone_active", columnList = "is_active")
        }
)
@SQLDelete(sql = "UPDATE setup_zone SET is_active = 0 WHERE zone_id = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
public class ZoneEntity extends AuditableJpaEntity {

    @Id
    @Column(name = "zone_id", nullable = false,length = 14)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_ZONE_ID")
    @SequenceGenerator(name = "SEQ_ZONE_ID", sequenceName = "SEQ_ZONE_SETUP", allocationSize = 1)
    private Long zoneId;

    @Column(name = "zone_code", length = 20)
    private String zoneCode;

    @Column(name = "zone_name", length = 100)
    private String zoneName;

    @Column(name="number_of_rows")
    private Integer numberOfRows;

    @ManyToOne
    @JoinColumn(name = "room_id", nullable = false)
    private RoomEntity room;

}
