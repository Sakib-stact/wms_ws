package com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvcleaning.entity;

import com.wms.warehouse.infrastructure.adapter.outbound.persistence.AuditableJpaEntity;
import com.wms.warehouse.infrastructure.adapter.outbound.persistence.rcvprocess.entity.RcvProcessEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.time.LocalDate;

@Entity
@Table(name = "TR_RCV_CLEANING")
@SQLDelete(sql = "UPDATE TR_RCV_CLEANING SET is_active = 0 WHERE CLEAN_ID = ?")
@SQLRestriction("is_active = 1")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RcvCleaningEntity extends AuditableJpaEntity {

    @Id
    @Column(name = "CLEAN_ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_RCV_CLEAN_ID")
    @SequenceGenerator(
            name = "SEQ_RCV_CLEAN_ID",
            sequenceName = "SEQ_RCV_CLEAN",
            allocationSize = 1
    )
    private Long cleanId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "PROCESS_ID",
            nullable = false,
            foreignKey = @ForeignKey(name = "FK_RCV_CLEAN_PROCESS")
    )
    private RcvProcessEntity process;

    @Column(name = "CLEANING_DATE")
    private LocalDate cleaningDate;

    @Column(name = "IS_PASSED")
    private Integer isPassed;

    @Column(name = "NOTE", length = 500)
    private String note;
}