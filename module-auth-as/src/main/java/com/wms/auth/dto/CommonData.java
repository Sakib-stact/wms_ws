package com.wms.auth.dto;

import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
@MappedSuperclass
public class CommonData {
    private String remarks;
    private Long entryBy;
    private LocalDateTime entryDate;
    private Long updateBy;
    private LocalDateTime updateDate;
    private Integer branchId;
    private Integer companyId;
    private Integer appId;
}
