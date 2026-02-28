package com.wms.setup.infrastructure.adapter.outbound.persistence.app.entity;

import com.wms.setup.infrastructure.annotations.CreatedCompanyId;
import com.wms.setup.infrastructure.annotations.CreatedDepartmentId;
import com.wms.setup.infrastructure.config.CompanyIdEntityListener;
import com.wms.setup.infrastructure.config.DepartmentEntityListener;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "setup_app",
uniqueConstraints = {
                @UniqueConstraint(name = "uk_app_code", columnNames = "app_code")
        },
        indexes = {
                @Index(name = "idx_app_id", columnList = "app_id"),
                @Index(name = "idx_app_code", columnList = "app_code")
        })
@SQLDelete(sql = "UPDATE company SET is_active = 0 WHERE company_id = ?")
@SQLRestriction("is_active = 1")
@EntityListeners({AuditingEntityListener.class, CompanyIdEntityListener.class, DepartmentEntityListener.class})
public class AppEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "app_id", nullable = false)
    private Long appId;

    @Column(name = "app_code", length = 10, nullable = false)
    private String appCode;

    @Column(name = "app_label", length = 150)
    private String appLabel;

    @Column(name = "app_type", length = 2)
    private String appType;

    @Column(name = "targeted_platform", length = 50)
    private String targetedPlatform;

    @Column(name = "version_code", length = 10)
    private String versionCode;

    @Column(name = "version_sl_no")
    private Integer versionSlNo;

    @Column(name = "last_update_type", length = 1)
    private String lastUpdateType;

    @Column(name = "is_active", nullable = false)
    private Integer isActive = 1;

    @Column(name = "company_id")
    @CreatedCompanyId
    private Integer companyId;

    @Column(name = "department_id")
    @CreatedDepartmentId
    private Integer departmentId;

    @Column(name = "entry_by")
    @CreatedBy
    private Long entryBy;

    @CreatedDate
    @Column(name = "created_at", nullable = false, columnDefinition = "timestamp")
    private Instant createdAt;

    @Column(name = "last_update_by")
    @LastModifiedBy
    private Long lastUpdateBy;

    @LastModifiedDate
    @Column(name = "last_updated_at", nullable = false, columnDefinition = "timestamp")
    private Instant lastUpdatedAt;
}
