package com.wms.setup.infrastructure.adapter.outbound.persistence.app.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "setup_app")
public class AppEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "app_id", nullable = false)
    private Long appId;

    @Column(name = "app_code", length = 10, nullable = false)
    private String appCode;

    @Column(name = "app_label", length = 150)
    private String appLabel;

    @Column(name = "app_type", length = 2)
    private String appType;

    @Column(name = "targeted_platform", length = 50)
    private String targetedPlatform;

    @Column(name = "version_code", length = 10)
    private String versionCode;

    @Column(name = "version_sl_no")
    private Integer versionSlNo;

    @Column(name = "last_update_type", length = 1)
    private String lastUpdateType;
}
