package com.wms.user.domain.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class Responsibility extends BaseEntity {
    private Long resId;
    private String resCode;
    private Long designationId;
    private String resTitle;
    private String resDes;
}