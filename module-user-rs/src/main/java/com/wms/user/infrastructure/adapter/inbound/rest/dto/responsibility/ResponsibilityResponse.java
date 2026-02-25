package com.wms.user.infrastructure.adapter.inbound.rest.dto.responsibility;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResponsibilityResponse {
    private Long    resId;
    private String  resCode;
    private Long    designationId;
    private String  desigName;
    private String  resTitle;
    private String  resDes;
    private Integer companyId;
    private Integer isActive;
    private Long    entryBy;
    private Instant createdAt;
    private Long    lastUpdateBy;
    private Instant lastUpdatedAt;
}