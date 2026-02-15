package com.wms.audit.infrastucture.adapter.outbound.persistance.entity;

import com.wms.audit.infrastucture.adapter.outbound.persistance.AuditableJpaEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(
        name = "audit_activity_log",
        indexes = {
                @Index(name = "idx_activity_company", columnList = "company_id"),
                @Index(name = "idx_activity_previousHash", columnList = "previousHash")
        },
        comment = "Server side activity tracking"
)
@SQLDelete(sql = "UPDATE audit_activity_log SET is_active = 0 WHERE menu_id = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
public class ActivityLogEntity extends AuditableJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_LOG_ID")
    @SequenceGenerator(name = "SEQ_LOG_ID", sequenceName = "SEQ_LOG", allocationSize = 1)
    private Long logId;

    @Column(nullable = false, length = 10)
    private String method;

    @Column(nullable = false, length = 2048)
    private String uri;

    @Column(name = "query_string", length = 2048)
    private String queryString;

    @Column(name = "request_body", columnDefinition = "TEXT")
    private String requestBody;

    @Column(name = "status_code")
    private Integer statusCode;

    @Column(name = "response_body", columnDefinition = "TEXT")
    private String responseBody;

    @Column(name = "ip_address", length = 45)
    private String ipAddress;

    @Column(name = "user_agent", length = 512)
    private String userAgent;

    @Column(name = "block_number", nullable = false)
    private Long blockNumber;

    @Column(name = "previous_hash", length = 64)
    private String previousHash;

    @Column(name = "current_hash", nullable = false, length = 64)
    private String currentHash;
}