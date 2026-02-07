package com.wms.commons.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ErrorDetails {
    private String propertyName;
    private String errorMsg;

    public ErrorDetails(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public ErrorDetails() {
    }
}