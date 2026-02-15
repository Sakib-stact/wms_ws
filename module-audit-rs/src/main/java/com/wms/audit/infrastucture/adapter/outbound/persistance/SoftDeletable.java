package com.wms.audit.infrastucture.adapter.outbound.persistance;

public interface SoftDeletable {
    Integer getIsActive();
    void setIsActive(Integer isActive);
}


