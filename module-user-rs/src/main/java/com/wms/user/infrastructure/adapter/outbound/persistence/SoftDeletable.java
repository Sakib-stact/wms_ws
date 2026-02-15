package com.wms.user.infrastructure.adapter.outbound.persistence;

public interface SoftDeletable {
    Integer getIsActive();
    void setIsActive(Integer isActive);
}


