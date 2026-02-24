package com.wms.setup.infrastructure.adapter.outbound.persistence;

import com.wms.setup.infrastructure.adapter.outbound.persistence.app.entity.AppEntity;
import com.wms.setup.infrastructure.annotations.CreatedAppId;
import com.wms.setup.infrastructure.annotations.CreatedCompanyId;
import com.wms.setup.infrastructure.annotations.CreatedDepartmentId;
import com.wms.setup.infrastructure.config.AppEntityListener;
import com.wms.setup.infrastructure.config.CompanyIdEntityListener;
import com.wms.setup.infrastructure.config.DepartmentEntityListener;
import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;

@MappedSuperclass
@EntityListeners({AuditingEntityListener.class, CompanyIdEntityListener.class, DepartmentEntityListener.class, AppEntityListener.class})
@Getter
@Setter
@NoArgsConstructor
public abstract class AuditableJpaEntity implements SoftDeletable {

    @Column(name = "is_active", nullable = false)
    private Integer isActive = 1;

    @Column(name = "app_id")
    @CreatedAppId
    private Integer appId;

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


