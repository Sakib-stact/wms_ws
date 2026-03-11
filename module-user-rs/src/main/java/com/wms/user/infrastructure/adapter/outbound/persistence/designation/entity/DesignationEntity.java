package com.wms.user.infrastructure.adapter.outbound.persistence.designation.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.wms.user.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import com.wms.user.infrastructure.adapter.outbound.persistence.responsibility.entity.ResponsibilityEntity;
import com.wms.user.infrastructure.annotations.CreatedCompanyId;
import com.wms.user.infrastructure.config.CompanyIdEntityListener;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
        name = "designation",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_designation_company_code", columnNames = {"company_id", "desig_code"})
        },
        indexes = {
                @Index(name = "idx_designation_company", columnList = "company_id"),
                @Index(name = "idx_designation_code",    columnList = "desig_code"),
                @Index(name = "idx_designation_active",  columnList = "is_active")
        }
)
@SQLDelete(sql = "UPDATE designation SET is_active = 0 WHERE designation_id = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@EntityListeners(CompanyIdEntityListener.class)
public class DesignationEntity extends AuditableJpaEntity {

    @Id
    @Column(name = "designation_id", nullable = false)
    @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_DESIGNATION_ID")
    @SequenceGenerator(name = "SEQ_DESIGNATION_ID", sequenceName = "SEQ_DESIGNATION", allocationSize = 1)
    private Long designationId;

    @Column(name = "desig_code", length = 10, nullable = false)
    private String desigCode;

    @Column(name = "desig_name", length = 50, nullable = false)
    private String desigName;

    @Column(name = "company_id")
    @CreatedCompanyId
    private Integer companyId;

    // Designation → UserDesignation (one designation can be assigned to many users)
    @OneToMany(mappedBy = "designation", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference("desig-userdesignations")
    private List<UserDesignationEntity> userDesignations = new ArrayList<>();

    // Designation → Responsibilities (one designation has many responsibilities)
    @OneToMany(mappedBy = "designation", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference("desig-responsibilities")
    private List<ResponsibilityEntity> responsibilities = new ArrayList<>();
}