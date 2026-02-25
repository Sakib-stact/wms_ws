package com.wms.setup.infrastructure.adapter.outbound.persistence.rcvparam.entity;

import com.wms.setup.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "SETUP_RCV_PARAMS",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "UK_SETUP_RCV_PARAMS_CODE",
                        columnNames = "PARAM_CODE"
                )
        })
@SQLDelete(sql = "UPDATE SETUP_RCV_PARAMS SET is_active = 0 WHERE PARAM_ID = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RcvParamEntity extends AuditableJpaEntity {

    @Id
    @Column(name = "PARAM_ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_RCV_PARAM_ID")
    @SequenceGenerator(
            name = "SEQ_RCV_PARAM_ID",
            sequenceName = "SEQ_RCV_PARAM",
            allocationSize = 1
    )
    private Integer paramId;

    @Column(name = "PARAM_CODE", length = 10)
    private String paramCode;

    @Column(name = "PARAM_LABEL", length = 150)
    private String paramLabel;
}