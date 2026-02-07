package com.wms.user.infrastructure.persistence.jpa;

public interface SoftDeletable {
    Integer getIsActive();
    void setIsActive(Integer isActive);
}


