package com.wms.user.infrastructure.persistence.jpa.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.wms.user.infrastructure.persistence.jpa.AuditableJpaEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.util.List;

@Entity
@Table(
        name = "menu",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_menu_company_code", columnNames = {"company_id", "menu_code"})
        },
        indexes = {
                @Index(name = "idx_menu_company", columnList = "company_id"),
                @Index(name = "idx_menu_code", columnList = "menu_code"),
                @Index(name = "idx_menu_active", columnList = "is_active")
        }
)
@SQLDelete(sql = "UPDATE menu SET is_active = 0 WHERE menu_id = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
public class MenuEntity extends AuditableJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_MENU_ID")
    @SequenceGenerator(name = "SEQ_MENU_ID", sequenceName = "SEQ_MENU", allocationSize = 1)
    private Integer menuId;
    private String menuCode;
    private String menuName;
    private String menuIcon;
    private Integer menuOrder;
    private Integer parentMenuId;
    private Integer isWelcomePage;
    private String route;
    @OneToMany(mappedBy="menu", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<MenuPermission> permissionList;
}
