package com.wms.setup.infrastructure.adapter.inbound.rest.dto.priority;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PriorityResponse {

    private Integer priorityId;
    private String priorityCode;
    private String priorityLabel;
    private String typeCode;
}
