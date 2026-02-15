package com.wms.audit.infrastucture.adapter.outbound.persistance.entity;

import com.wms.audit.infrastucture.adapter.outbound.persistance.AuditableJpaEntity;
import com.wms.audit.infrastucture.adapter.outbound.persistance.enums.ActivityType;
import com.wms.audit.infrastucture.adapter.outbound.persistance.enums.Platform;
import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(
        name = "user_activity_event",
        indexes = {
                @Index(name = "idx_event_user", columnList = "userId"),
                @Index(name = "idx_event_feature", columnList = "featureCode"),
                @Index(name = "idx_event_time", columnList = "eventTime")
        },
        comment = "Every event tracking under a session id from client application"
)
public class UserActivityEvent extends AuditableJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_SESSION_EVENT_ID")
    @SequenceGenerator(name = "SEQ_SESSION_EVENT_ID", sequenceName = "SEQ_SESSION_EVENT", allocationSize = 1)
    private Long eventId;
    private Long sessionId;

    @Enumerated(EnumType.STRING)
    private ActivityType activityType;

    // UI Tracking
    private String pageName;        // /dashboard
    private String screenName;      // Mobile screen
    private String featureCode;     // VIEW_DEPT, CREATE_ORDER
    private String moduleName;      // WMS, HR, SALES

    private String action;          // CLICK, VIEW, SUBMIT

    private Instant eventTime;

    private Long durationMillis;    // time spent on page / feature

    private String referrer;

    @Enumerated(EnumType.STRING)
    private Platform platform;

    @Column(columnDefinition = "jsonb")
    private String eventData;       // dynamic payload
}
