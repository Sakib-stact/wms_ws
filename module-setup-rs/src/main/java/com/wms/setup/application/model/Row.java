package com.wms.setup.application.model;

import com.wms.setup.infrastructure.adapter.inbound.rest.dto.room.RoomCreateRequest;

public class Row {

    private Integer rowId;
    private String rowCode;
    private String rowName;
    private RoomCreateRequest room;

    public Row(Integer rowId, String rowCode, String rowName, RoomCreateRequest room) {
        this.rowId = rowId;
        this.rowCode = rowCode;
        this.rowName = rowName;
        this.room = room;
    }

    public Integer getRowId() {
        return rowId;
    }

    public String getRowCode() {
        return rowCode;
    }

    public String getRowName() {
        return rowName;
    }

    public RoomCreateRequest getRoom() {
        return room;
    }
    public void update(String rowCode, String rowName) {
        this.rowCode = rowCode;
        this.rowName = rowName;
    }
}
