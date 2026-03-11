package com.wms.user.infrastructure.adapter.outbound.persistence.user.entity;

import com.wms.user.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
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
        name = "user_attachment",
        indexes = {
                @Index(name = "idx_user_attachment_user", columnList = "user_id"),
                @Index(name = "idx_user_attachment_active", columnList = "is_active")
        }
)
@SQLDelete(sql = "UPDATE user_attachment SET is_active = 0 WHERE attach_id = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
public class UserAttachmentEntity extends AuditableJpaEntity {

    @Id
    @Column(name = "attach_id", nullable = false)
    @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_ATTACH_ID")
    @SequenceGenerator(name = "SEQ_ATTACH_ID", sequenceName = "SEQ_ATTACH", allocationSize = 1)
    private Long attachId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, foreignKey = @ForeignKey(name = "fk_user_attachment_user"))
    @ToString.Exclude
    private UserEntity user;

    @Column(name = "file_path", length = 200, nullable = false)
    private String filePath;

}


