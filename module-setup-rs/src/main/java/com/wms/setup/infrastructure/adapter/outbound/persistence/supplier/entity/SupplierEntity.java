package com.wms.setup.infrastructure.adapter.outbound.persistence.supplier.entity;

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
@Table(name = "SETUP_SUPPLIER",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "UK_SETUP_SUPPLIER_CODE",
                        columnNames = "SUPPLIER_CODE"
                )
        })
@SQLDelete(sql = "UPDATE SETUP_SUPPLIER SET is_active = 0 WHERE SUPPLIER_ID = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SupplierEntity extends AuditableJpaEntity {

    @Id
    @Column(name = "SUPPLIER_ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_SUPPLIER_ID")
    @SequenceGenerator(
            name = "SEQ_SUPPLIER_ID",
            sequenceName = "SEQ_SUPPLIER",
            allocationSize = 1
    )
    private Integer supplierId;

    @Column(name = "SUPPLIER_CODE", length = 20)
    private String supplierCode;

    @Column(name = "SUPPLIER_NAME", length = 200)
    private String supplierName;

    /**
     * Many suppliers belong to one country
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "COUNTRY_ID",
            nullable = false,
            foreignKey = @ForeignKey(name = "FK_SUPPLIER_COUNTRY")
    )
    private Country country;

    @Column(name = "CONTACT_PERSON", length = 150)
    private String contactPerson;

    @Column(name = "CONTACT_NUMBER", length = 30)
    private String contactNumber;

    @Column(name = "EMAIL_ADDRESS", length = 150)
    private String emailAddress;

    @Column(name = "SUPPLIER_ADDRESS", length = 500)
    private String supplierAddress;
    
}