package com.wms.user.infrastructure.adapter.outbound.persistence.designation.entity;

import com.wms.user.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(
        name = "designation",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_designation_company_code", columnNames = {"company_id", "desig_code"})
        },
        indexes = {
                @Index(name = "idx_designation_company", columnList = "company_id"),
                @Index(name = "idx_designation_code", columnList = "desig_code"),
                @Index(name = "idx_designation_active", columnList = "is_active")
        }
)
@SQLDelete(sql = "UPDATE designation SET is_active = 0 WHERE designation_id = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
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
}


