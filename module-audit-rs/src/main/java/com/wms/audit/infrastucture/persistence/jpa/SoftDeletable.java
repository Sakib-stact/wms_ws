package com.wms.audit.infrastucture.persistence.jpa;

public interface SoftDeletable {
    Integer getIsActive();
    void setIsActive(Integer isActive);
}


