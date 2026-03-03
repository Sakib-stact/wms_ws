package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.document;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DocumentResponse {

    private Integer docId;
    private Long notificationId;
    private Long reqId;
    private Integer docTypeId;
    private String mimeType;
}