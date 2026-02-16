package com.wms.setup.infrastucture.adapter.outbound.persistence.company.entity;


import jakarta.persistence.*;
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

@Entity
@Table(
        name = "company",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_company_code", columnNames = "company_code")
        },
        indexes = {
                @Index(name = "idx_company_id", columnList = "company_id"),
                @Index(name = "idx_company_code", columnList = "company_code"),
                @Index(name = "idx_company_active", columnList = "is_active")
        }
)
@SQLDelete(sql = "UPDATE company SET is_active = 0 WHERE company_id = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
//@EntityListeners({AuditingEntityListener.class, CompanyIdEntityListener.class})
public class CompanyEntity {

    @Id
    @Column(name = "company_id", nullable = false,length = 14)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_COMPANY_ID")
    @SequenceGenerator(name = "SEQ_COMPANY_ID", sequenceName = "SEQ_COMPANY", allocationSize = 1)
    private Long companyId;

    @Column(name = "company_code", length = 10, nullable = false)
    private String companyCode;

    @Column(name = "company_name", length = 100, nullable = false)
    private String companyName;

    @Column(name = "estd_year",length = 4)
    private Integer estdYear;

    @Column(name = "slogan", length = 200)
    private String slogan;

    @Column(name = "address", length = 200)
    private String address;

    @Column(name = "head_office_address", length = 200)
    private String headOfficeAddress;

    @Column(name = "is_mother_company",length = 1)
    private int isMotherCompany;

    @Column(name = "parent_company_id",length = 14)
    private long parentCompanyId;

    @Column(name = "company_logo",length = 200)
    private String companyLogo;

    @Column(name = "is_active", nullable = false)
    private Integer isActive = 1;

    @Column(name = "entry_by",length = 14)
    @CreatedBy
    private Long entryBy;

    @CreatedDate
    @Column(name = "created_at", nullable = false, columnDefinition = "timestamp")
    private Instant createdAt;

    @Column(name = "update_by")
    @LastModifiedBy
    private Long updateBy;

    @LastModifiedDate
    @Column(name = "updated_at", nullable = false, columnDefinition = "timestamp")
    private Instant updatedAt;


}
