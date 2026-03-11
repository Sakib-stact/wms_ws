package com.wms.setup.infrastructure.adapter.inbound.rest.dto.rcvparam;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RcvParamResponse {

    private Integer paramId;
    private String paramCode;
    private String paramLabel;
}