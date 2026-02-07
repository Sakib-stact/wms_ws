package com.wms.user.infrastructure.persistence.jpa.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.wms.user.infrastructure.persistence.jpa.AuditableJpaEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.Column;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.time.ZonedDateTime;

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
public class MenuPermission extends AuditableJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_MENU_PERMISSION_ID")
    @SequenceGenerator(name = "SEQ_MENU_PERMISSION_ID", sequenceName = "SEQ_MENU_PERMISSION", allocationSize = 1)
    private Long permissionId;
    private String perUId;
    private Long accessFor;
    private Long accessForRole;
    @Column(length = 2, columnDefinition = "varchar(2) comment 'P=Permanent, T = Temporary'")
    private String accessType;
    private ZonedDateTime tempStartDate;
    private ZonedDateTime tempEndDate;
    @Column(length = 1, columnDefinition = "INTEGER(1) comment 'Full Access'")
    private Integer isAllAccess;
    @Column(length = 1, columnDefinition = "INTEGER(1) comment 'View and create Access'")
    private Integer isCreateAccess;
    @Column(length = 1, columnDefinition = "INTEGER(1) comment 'View and update Access'")
    private Integer isUpdateAccess;
    @Column(length = 1, columnDefinition = "INTEGER(1) comment 'Delete Access - only soft delete'")
    private Integer isDeleteAccess;
    @Column(length = 1, columnDefinition = "INTEGER(1) comment 'Only view and approval Access'")
    private Integer isApprovalAccess;
    @Column(length = 1, columnDefinition = "INTEGER(1) comment 'Only view Access'")
    private Integer isViewAccess;

    @ManyToOne
    @JoinColumn(name="menu_id", nullable=false)
    @JsonBackReference
    private MenuEntity menu;

}
