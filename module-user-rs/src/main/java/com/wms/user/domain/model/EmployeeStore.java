package com.wms.user.domain.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class EmployeeStore extends BaseEntity {

    private Long empStoreId;
    private Long userId;
    private Integer storeId;
}


