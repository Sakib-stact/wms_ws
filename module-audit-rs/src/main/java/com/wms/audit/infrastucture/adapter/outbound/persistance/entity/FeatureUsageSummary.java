package com.wms.audit.infrastucture.adapter.outbound.persistance.entity;

import com.wms.audit.infrastucture.adapter.outbound.persistance.AuditableJpaEntity;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(
        name = "feature_usage_summary",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"featureCode", "usageDate", "companyId"}
        ),
        comment = "This is used for UserActivityEvent Summery.Every night at 23:59:59 will run a job from UserActivityEvent and make a summery and insert into it"
)
public class FeatureUsageSummary extends AuditableJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_SESSION_EVENT_SUMMERY_ID")
    @SequenceGenerator(name = "SEQ_SESSION_EVENT_SUMMERY_ID", sequenceName = "SEQ_SESSION_EVENT_SUMMERY", allocationSize = 1)
    private Long summeryId;
    private String featureCode;
    private LocalDate usageDate;

    private Long totalHits;
    private Long uniqueUsers;
    private Long totalDurationSeconds;
}
