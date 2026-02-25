package com.wms.user.infrastructure.adapter.inbound.rest.dto.userdesignation;

import lombok.Builder;
import lombok.Data;
import java.time.Instant;

@Data
@Builder
public class UserDesignationResponse {
    private Long    userDesigId;
    private Long    userId;
    private String  userName;
    private Long    designationId;
    private String  desigName;
    private Integer isActive;
    private Long    entryBy;
    private Instant createdAt;
}