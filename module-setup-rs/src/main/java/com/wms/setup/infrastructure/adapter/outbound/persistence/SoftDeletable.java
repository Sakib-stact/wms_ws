package com.wms.setup.infrastructure.adapter.outbound.persistence;

public interface SoftDeletable {
    Integer getIsActive();
    void setIsActive(Integer isActive);
}


