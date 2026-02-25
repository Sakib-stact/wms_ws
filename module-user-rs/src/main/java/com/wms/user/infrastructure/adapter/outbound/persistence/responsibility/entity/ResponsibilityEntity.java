package com.wms.user.infrastructure.adapter.outbound.persistence.responsibility.entity;

import com.wms.user.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import com.wms.user.infrastructure.adapter.outbound.persistence.designation.entity.DesignationEntity;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(
        name = "responsibility",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_responsibility_company_code", columnNames = {"company_id", "res_code"})
        },
        indexes = {
                @Index(name = "idx_responsibility_company",     columnList = "company_id"),
                @Index(name = "idx_responsibility_code",        columnList = "res_code"),
                @Index(name = "idx_responsibility_designation", columnList = "designation_id"),
                @Index(name = "idx_responsibility_active",      columnList = "is_active")
        }
)
@SQLDelete(sql = "UPDATE responsibility SET is_active = 0 WHERE res_id = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
public class ResponsibilityEntity extends AuditableJpaEntity {

    @Id
    @Column(name = "res_id", nullable = false)
    @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_RES_ID")
    @SequenceGenerator(name = "SEQ_RES_ID", sequenceName = "SEQ_RES", allocationSize = 1)
    private Long resId;

    @Column(name = "res_code", length = 10, nullable = false)
    private String resCode;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "designation_id", nullable = false, foreignKey = @ForeignKey(name = "fk_responsibility_designation"))
    @ToString.Exclude
    private DesignationEntity designation;

    @Column(name = "res_title", length = 200, nullable = false)
    private String resTitle;

    @Column(name = "res_des", length = 400)
    private String resDes;
}