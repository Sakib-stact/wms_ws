package com.wms.setup.infrastructure.adapter.outbound.persistence.manufacture.entity;

import com.wms.setup.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import com.wms.setup.infrastructure.adapter.outbound.persistence.country.entity.Country;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "SETUP_MANUFACTURE",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "UK_SETUP_MANUFACTURE_CODE",
                        columnNames = "MF_CODE"
                )
        })
@SQLDelete(sql = "UPDATE SETUP_MANUFACTURE SET is_active = 0 WHERE MF_ID = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ManufactureEntity extends AuditableJpaEntity {

    @Id
    @Column(name = "MF_ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_MF_ID")
    @SequenceGenerator(
            name = "SEQ_MF_ID",
            sequenceName = "SEQ_MANUFACTURE",
            allocationSize = 1
    )
    private Integer mfId;

    @Column(name = "MF_CODE", length = 10)
    private String mfCode;

    @Column(name = "MF_NAME", length = 150)
    private String mfName;

    /**
     * Many manufactures belong to one country
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "COUNTRY_ID",
            nullable = false,
            foreignKey = @ForeignKey(name = "FK_MANUFACTURE_COUNTRY")
    )
    private Country country;

    @Column(name = "CONTACT_PERSON", length = 150)
    private String contactPerson;

    @Column(name = "CONTACT_NUMBER", length = 30)
    private String contactNumber;

    @Column(name = "EMAIL_ADDRESS", length = 150)
    private String emailAddress;

    @Column(name = "MANUFACTURER_ADDRESS", length = 500)
    private String manufacturerAddress;
}