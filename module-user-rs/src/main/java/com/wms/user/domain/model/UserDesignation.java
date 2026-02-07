package com.wms.user.domain.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class UserDesignation extends BaseEntity {

    private Long userDesigId;
    private Long userId;
    private Long desigId;
}


