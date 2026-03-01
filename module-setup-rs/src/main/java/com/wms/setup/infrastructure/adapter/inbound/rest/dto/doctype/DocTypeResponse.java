package com.wms.setup.infrastructure.adapter.inbound.rest.dto.doctype;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DocTypeResponse {

    private Integer docTypeId;
    private String docTypeCode;
    private String docTypeLabel;
}
