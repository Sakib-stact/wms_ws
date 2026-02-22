package com.wms.setup.infrastructure.adapter.outbound.persistence.country.entity;

import com.wms.setup.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "SETUP_COUNTRY",
        uniqueConstraints = {
            @UniqueConstraint(
                name = "UK_SETUP_COUNTRY_ISO",
                columnNames = "ISO"
        )
})
@SQLDelete(sql = "UPDATE SETUP_COUNTRY SET is_active = 0 WHERE COUNTRY_ID = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Country extends AuditableJpaEntity {

    @Id
    @Column(name = "COUNTRY_ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_COUNTRY_ID")
    @SequenceGenerator(name = "SEQ_COUNTRY_ID", sequenceName = "SEQ_COUNTRY", allocationSize = 1)
    private Integer countryId;

    @Column(name = "COUNTRY_NAME", length = 100)
    private String countryName;

    @Column(name = "NICE_NAME", length = 100)
    private String niceName;

    @Column(name = "PHONE_CODE", length = 10)
    private String phoneCode;

    @Column(name = "ISO_NUMCODE")
    private Integer isoNumcode;

    @Column(name = "ISO", length = 100)
    private String iso;

    @Column(name = "ISO3", length = 100)
    private String iso3;
}
