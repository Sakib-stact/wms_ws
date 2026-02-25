package com.wms.user.infrastructure.adapter.inbound.rest.dto.designation;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DesignationResponse {

    private Long designationId;
    private String desigCode;
    private String desigName;
    private Integer isActive;
    private Integer appId;
    private Integer departmentId;
    private Long entryBy;
    private Instant createdAt;
    private Long lastUpdateBy;
    private Instant lastUpdatedAt;
}