package com.wms.warehouse.infrastructure.adapter.inbound.rest.dto.document;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DocumentCreateRequest {

    private Long notificationId;

    private Long reqId;

    @NotNull
    private Integer docTypeId;

    @NotBlank
    @Size(max = 30)
    private String mimeType;
}