package com.wms.user.infrastructure.adapter.outbound.persistence.menu.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.wms.user.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import com.wms.user.infrastructure.adapter.outbound.persistence.menu.enums.MenuAccessType;
import com.wms.user.infrastructure.adapter.outbound.persistence.menu.enums.MenuAction;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.Column;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(
        name = "menu_permission",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_menu_permission_company_code", columnNames = {"company_id", "menu_code"})
        },
        indexes = {
                @Index(name = "idx_menu_permission_company", columnList = "company_id"),
                @Index(name = "idx_menu_permission_code", columnList = "menu_code"),
                @Index(name = "idx_menu_permission_active", columnList = "is_active")
        }
)
@SQLDelete(sql = "UPDATE menu_permission SET is_active = 0 WHERE menu_id = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
public class MenuPermissionEntity extends AuditableJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_MENU_PERMISSION_ID")
    @SequenceGenerator(name = "SEQ_MENU_PERMISSION_ID", sequenceName = "SEQ_MENU_PERMISSION", allocationSize = 1)
    private Long permissionId;
    private String perUId;
    private Long accessFor;
    private Long accessForRole;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name="menu_permission_actions",
            joinColumns=@JoinColumn(name="permission_id")
    )
    @Enumerated(EnumType.STRING)
    @Column(name="action")
    private Set<MenuAction> actions = new HashSet<>();

    @Enumerated(EnumType.STRING)
    private MenuAccessType accessType = MenuAccessType.PERMANENT;

    private Instant validFrom;
    private Instant validUntil;

    @ManyToOne
    @JoinColumn(name="menu_id", nullable=false)
    @JsonBackReference
    private MenuEntity menu;

}
