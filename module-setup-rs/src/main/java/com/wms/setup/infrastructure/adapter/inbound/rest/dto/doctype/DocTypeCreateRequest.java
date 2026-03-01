package com.wms.setup.infrastructure.adapter.inbound.rest.dto.doctype;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DocTypeCreateRequest {

    @NotBlank(message = "Document type code is required")
    @Size(max = 10, message = "Document type code must not exceed 10 characters")
    private String docTypeCode;

    @Size(max = 150, message = "Document type label must not exceed 150 characters")
    private String docTypeLabel;
}
