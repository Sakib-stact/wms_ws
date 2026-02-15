package com.wms.user.infrastructure.adapter.outbound.persistence.store.entity;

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
        name = "employee_store",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_employee_store_user_store", columnNames = {"user_id", "store_id"})
        },
        indexes = {
                @Index(name = "idx_employee_store_user", columnList = "user_id"),
                @Index(name = "idx_employee_store_store", columnList = "store_id"),
                @Index(name = "idx_employee_store_active", columnList = "is_active")
        }
)
@SQLDelete(sql = "UPDATE employee_store SET is_active = 0 WHERE emp_store_id = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
public class EmployeeStoreEntity extends AuditableJpaEntity {

    @Id
    @Column(name = "emp_store_id", nullable = false)
    @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_STORE_ID")
    @SequenceGenerator(name = "SEQ_STORE_ID", sequenceName = "SEQ_STORE", allocationSize = 1)
    private Long empStoreId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, foreignKey = @ForeignKey(name = "fk_employee_store_user"))
    @ToString.Exclude
    private UserEntity user;

    @Column(name = "store_id", nullable = false)
    private Integer storeId;
}


