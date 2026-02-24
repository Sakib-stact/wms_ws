package com.wms.setup.infrastructure.adapter.inbound.rest.dto.room;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoomResponse {

    private Long roomId;

    private String roomCode;

    private Long floorId;

    private String roomName;

    private Double roomLengthInMeter;

    private Double roomWidthInMeter;

    private Double roomHeightInMeter;

    private Double usableAreaInSqm;

}
