package com.wms.audit.infrastucture.adapter.outbound.persistance.entity;

import com.wms.audit.infrastucture.adapter.outbound.persistance.AuditableJpaEntity;
import com.wms.audit.infrastucture.adapter.outbound.persistance.enums.RecordType;
import com.wms.audit.infrastucture.adapter.outbound.persistance.enums.SignatureMeaning;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table( name = "audit_electronic_signature",
        comment = "Insert a record into audit_electronic_signature only at the moment a user legally signs a regulated record." +
                "Not:" +
                "when the record is created, " +
                "when it’s auto-saved, " +
                "when it’s just viewed" +
                "When should insert:" +
                "Only when there is explicit human intent to sign. eg. Clicks REVIEWED/ QA_RELEASED/ Approve / Reject / Sign")
@SQLDelete(sql = "UPDATE audit_electronic_signature SET is_active = 0 WHERE sign_id = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
public class ElectronicSignature extends AuditableJpaEntity {

    @Id
    @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_SIGN_ID")
    @SequenceGenerator(name = "SEQ_SIGN_ID", sequenceName = "SEQ_SIGN", allocationSize = 1)
    @Column(name = "sign_id")
    private Long signId;

    @Column(name = "user_id")
    private Long userId;

    @Enumerated(EnumType.STRING)
    @Column(name = "record_type", length = 50, nullable = false)
    private RecordType recordType;

    @Column(name = "record_id")
    private Long recordId;

    @Enumerated(EnumType.STRING)
    @Column(name = "meaning", length = 100)
    private SignatureMeaning meaning;

    @Column(name = "ip_address", length = 50)
    private String ipAddress;

    @Column(name = "block_number", nullable = false)
    private Long blockNumber;

    @Column(name = "signature_hash", length = 256)
    private String signatureHash;

    @Column(name = "previous_hash", length = 256)
    private String previousHash;
}
