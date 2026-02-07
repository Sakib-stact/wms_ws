package com.wms.auth.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ErrorDetails {
    private String propertyName;
    private String errorMsg;
}
