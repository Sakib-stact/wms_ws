package com.wms.user.domain.model;

import lombok.Data;

@Data
public class Designation extends BaseEntity {

    private Long designationId;
    private String desigCode;
    private String desigName;
}


