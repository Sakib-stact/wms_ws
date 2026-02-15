package com.wms.audit.infrastucture.adapter.outbound.persistance.entity;

import com.wms.audit.infrastucture.adapter.outbound.persistance.AuditableJpaEntity;
import com.wms.audit.infrastucture.adapter.outbound.persistance.enums.Platform;
import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(
        name = "user_session_analytics",
        indexes = {
                @Index(name = "idx_session_user", columnList = "userId"),
                @Index(name = "idx_session_start", columnList = "sessionStart"),
                @Index(name = "idx_platform", columnList = "platform")
        },
        comment = "Session Tracking from Client Applications. When login then session will be start and frontend application cache the session id, when UserActivityEvent->ActivityType->EXIT_SESSION then should be calculate and update this table"
)
public class UserSessionAnalytics extends AuditableJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_SESSION_ANALYTICS_ID")
    @SequenceGenerator(name = "SEQ_SESSION_ANALYTICS_ID", sequenceName = "SEQ_SESSION_ANALYTICS", allocationSize = 1)
    private Long sessionId;
    @Enumerated(EnumType.STRING)
    private Platform platform; // WEB, ANDROID, IOS

    private String deviceId;
    private String deviceModel;
    private String os;
    private String appVersion;
    private String browser;

    private String countryCode;
    private Double lat;
    private Double lng;
    private String ipAddress;

    private Instant sessionStart;
    private Instant sessionEnd;

    private Long totalDurationSeconds;

    @Column(columnDefinition = "jsonb")
    private String metadata;
}
