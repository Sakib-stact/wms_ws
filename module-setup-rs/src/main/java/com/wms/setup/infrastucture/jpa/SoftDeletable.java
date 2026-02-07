package com.wms.setup.infrastucture.jpa;

public interface SoftDeletable {
    Integer getIsActive();
    void setIsActive(Integer isActive);
}


