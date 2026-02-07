package com.wms.user.domain.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class UserAttachment extends BaseEntity {

    private Long attachId;
    private Long userId;
    private String filePath;
}


