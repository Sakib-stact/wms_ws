package com.wms.user.infrastructure.adapter.outbound.persistence.user.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.wms.user.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import com.wms.user.infrastructure.adapter.outbound.persistence.department.entity.UserDepartmentEntity;
import com.wms.user.infrastructure.adapter.outbound.persistence.designation.entity.UserDesignationEntity;
import com.wms.user.infrastructure.adapter.outbound.persistence.user.enums.Gender;
import com.wms.user.infrastructure.adapter.outbound.persistence.user.enums.UserStatus;
import com.wms.user.infrastructure.annotations.CreatedCompanyId;
import com.wms.user.infrastructure.config.CompanyIdEntityListener;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;
import org.hibernate.proxy.HibernateProxy;
import org.mapstruct.Builder;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(
        name = "app_user",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_user_company_code",  columnNames = {"company_id", "user_code"}),
                @UniqueConstraint(name = "uk_user_company_email", columnNames = {"company_id", "email"})
        },
        indexes = {
                @Index(name = "idx_user_company", columnList = "company_id"),
                @Index(name = "idx_user_code",    columnList = "user_code"),
                @Index(name = "idx_user_name",    columnList = "user_name"),
                @Index(name = "idx_user_email",   columnList = "email"),
                @Index(name = "idx_user_active",  columnList = "is_active")
        }
)
@SQLDelete(sql = "UPDATE app_user SET is_active = 0 WHERE user_id = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
@EntityListeners(CompanyIdEntityListener.class)
public class UserEntity extends AuditableJpaEntity {

    @Id
    @Column(name = "user_id", nullable = false)
    @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_USER_ID")
    @SequenceGenerator(name = "SEQ_USER_ID", sequenceName = "SEQ_USER", allocationSize = 1)
    private Long userId;


    @Column(name = "company_id")
    @CreatedCompanyId
    private Integer companyId;

    @Column(name = "user_code", length = 20, nullable = false)
    private String userCode;

    @Column(name = "user_name", length = 20, nullable = false)
    private String userName;

    @Column(name = "user_full_name", length = 50)
    private String userFullName;

    @Column(name = "password", length = 200)
    private String password;

    @Column(name = "email", length = 50)
    private String email;

    @Column(name = "mobile_no_1", length = 20)
    private String mobileNo1;

    @Column(name = "mobile_no_2", length = 20)
    private String mobileNo2;

    @Column(name = "current_address", length = 150)
    private String currentAddress;

    @Column(name = "permanent_address", length = 150)
    private String permanentAddress;

    @Column(name = "nationality", length = 100)
    private String nationality;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Column(name = "avatar_url", length = 250)
    private String avatarUrl;

    @Enumerated(EnumType.STRING)
    private UserStatus status;


    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference("user-departments")
    private List<UserDepartmentEntity> userDepartments = new ArrayList<>();


    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference("user-designations")
    private List<UserDesignationEntity> userDesignations = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference("user-attachments")
    private List<UserAttachmentEntity> attachments = new ArrayList<>();


    @Override
    public final boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;
        Class<?> oEffectiveClass = o instanceof HibernateProxy
                ? ((HibernateProxy) o).getHibernateLazyInitializer().getPersistentClass()
                : o.getClass();
        Class<?> thisEffectiveClass = this instanceof HibernateProxy
                ? ((HibernateProxy) this).getHibernateLazyInitializer().getPersistentClass()
                : this.getClass();
        if (thisEffectiveClass != oEffectiveClass) return false;
        UserEntity that = (UserEntity) o;
        return getUserId() != null && Objects.equals(getUserId(), that.getUserId());
    }

    @Override
    public final int hashCode() {
        return this instanceof HibernateProxy
                ? ((HibernateProxy) this).getHibernateLazyInitializer().getPersistentClass().hashCode()
                : getClass().hashCode();
    }

    /**
     * Relative path of the primary profile image.
     * e.g. "user-profiles/uuid.jpg"
     * Full URL is built via FileStorageService.buildUrl()
     */
    @Column(name = "profile_image", length = 250)
    private String profileImage;
}