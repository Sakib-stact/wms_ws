package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.document;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DocumentUpdateRequest {

    private Long notificationId;

    private Long reqId;

    private Integer docTypeId;

    @Size(max = 30)
    private String mimeType;
}
