package com.wms.audit.infrastucture.adapter.outbound.persistance.entity;

import com.wms.audit.infrastucture.adapter.outbound.persistance.AuditableJpaEntity;
import com.wms.audit.infrastucture.adapter.outbound.persistance.enums.ActionType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(
        name = "audit_log",
        indexes = {
                @Index(name = "idx_activity_company", columnList = "company_id"),
                @Index(name = "idx_activity_previousHash", columnList = "previousHash")
        }
)
@Getter
@Setter
@NoArgsConstructor
public class AuditLogEntity extends AuditableJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "audit_id")
    private Long auditId;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "user_name", length = 100)
    private String userName;

    @Column(name = "user_role", length = 50)
    private String userRole;

    @Column(name = "module_name", length = 100)
    private String moduleName;

    @Column(name = "table_name", length = 100)
    private String tableName;

    @Column(name = "record_id")
    private Long recordId;

    @Enumerated(EnumType.STRING)
    @Column(name = "action_type", length = 10)
    private ActionType actionType;

    @Column(name = "changed_fields", columnDefinition = "TEXT")
    private String changedFields;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "old_data", columnDefinition = "jsonb")
    private String oldData;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "new_data", columnDefinition = "jsonb")
    private String newData;

    @Column(name = "change_reason", length = 500)
    private String changeReason;

    @CreationTimestamp
    @Column(name = "change_timestamp", columnDefinition = "timestamptz")
    private OffsetDateTime changeTimestamp;

    @Column(name = "ip_address", length = 50)
    private String ipAddress;

    @Column(name = "application_name", length = 50)
    private String applicationName;

    @Column(name = "transaction_id")
    private UUID transactionId;

    @Column(name = "hash_value", length = 256)
    private String hashValue;

    @Column(name = "previous_hash", length = 256)
    private String previousHash;
}
