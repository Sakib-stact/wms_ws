package com.wms.user.infrastructure.adapter.outbound.persistence.designation.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.wms.user.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import com.wms.user.infrastructure.adapter.outbound.persistence.user.entity.UserEntity;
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
        name = "user_designation",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_user_designation_user_desig", columnNames = {"user_id", "desig_id"})
        },
        indexes = {
                @Index(name = "idx_user_designation_user", columnList = "user_id"),
                @Index(name = "idx_user_designation_desig", columnList = "desig_id"),
                @Index(name = "idx_user_designation_active", columnList = "is_active")
        }
)
@SQLDelete(sql = "UPDATE user_designation SET is_active = 0 WHERE user_desig_id = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
public class UserDesignationEntity extends AuditableJpaEntity {

    @Id
    @Column(name = "user_desig_id", nullable = false)
    @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_USER_DESIG_ID")
    @SequenceGenerator(name = "SEQ_USER_DESIG_ID", sequenceName = "SEQ_USER_DESIG", allocationSize = 1)
    private Long userDesigId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, foreignKey = @ForeignKey(name = "fk_user_designation_user"))
    @ToString.Exclude
    @JsonBackReference
    private UserEntity user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "desig_id", nullable = false, foreignKey = @ForeignKey(name = "fk_user_designation_designation"))
    @ToString.Exclude
    private DesignationEntity designation;
}


