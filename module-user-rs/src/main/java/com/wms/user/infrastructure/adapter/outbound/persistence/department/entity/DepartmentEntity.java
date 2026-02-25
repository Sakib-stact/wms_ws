package com.wms.user.infrastructure.adapter.outbound.persistence.department.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.wms.user.infrastructure.annotations.CreatedCompanyId;
import com.wms.user.infrastructure.config.CompanyIdEntityListener;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
        name = "department",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_department_company_code", columnNames = {"company_id", "dept_code"})
        },
        indexes = {
                @Index(name = "idx_department_company", columnList = "company_id"),
                @Index(name = "idx_department_code",    columnList = "dept_code"),
                @Index(name = "idx_department_active",  columnList = "is_active")
        }
)
@SQLDelete(sql = "UPDATE department SET is_active = 0 WHERE dept_id = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
@EntityListeners({AuditingEntityListener.class, CompanyIdEntityListener.class})
public class DepartmentEntity {

    @Id
    @Column(name = "dept_id", nullable = false)
    @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_DEPT_ID")
    @SequenceGenerator(name = "SEQ_DEPT_ID", sequenceName = "SEQ_DEPT", allocationSize = 1)
    private Integer deptId;

    @Column(name = "dept_code", length = 10, nullable = false)
    private String deptCode;

    @Column(name = "dept_name", length = 100, nullable = false)
    private String deptName;

    @Column(name = "is_active", nullable = false)
    private Integer isActive = 1;

    @Column(name = "app_id")
    private Integer appId;

    @Column(name = "company_id")
    @CreatedCompanyId
    private Integer companyId;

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

    // Department → UserDepartment (one department can have many users)
    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference("dept-userdepartments")
    private List<UserDepartmentEntity> userDepartments = new ArrayList<>();
}