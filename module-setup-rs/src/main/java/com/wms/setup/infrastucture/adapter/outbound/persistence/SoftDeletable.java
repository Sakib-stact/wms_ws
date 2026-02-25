package com.wms.setup.infrastucture.adapter.outbound.persistence;

public interface SoftDeletable {
    Integer getIsActive();
    void setIsActive(Integer isActive);
}


