package com.wms.user.infrastructure.adapter.outbound.persistence.department.entity;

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
        name = "user_department",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_user_department_user_dept", columnNames = {"user_id", "dept_id"})
        },
        indexes = {
                @Index(name = "idx_user_department_user", columnList = "user_id"),
                @Index(name = "idx_user_department_dept", columnList = "dept_id"),
                @Index(name = "idx_user_department_active", columnList = "is_active")
        }
)
@SQLDelete(sql = "UPDATE user_department SET is_active = 0 WHERE user_dept_id = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
public class UserDepartmentEntity extends AuditableJpaEntity {

    @Id
    @Column(name = "user_dept_id", nullable = false)
    @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_USER_DEPT_ID")
    @SequenceGenerator(name = "SEQ_USER_DEPT_ID", sequenceName = "SEQ_USER_DEPT", allocationSize = 1)
    private Long userDeptId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, foreignKey = @ForeignKey(name = "fk_user_department_user"))
    @ToString.Exclude
    private UserEntity user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "dept_id", nullable = false, foreignKey = @ForeignKey(name = "fk_user_department_department"))
    @ToString.Exclude
    private DepartmentEntity department;
}


