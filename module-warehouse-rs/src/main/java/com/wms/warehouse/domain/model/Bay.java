package com.wms.warehouse.domain.model;

public class Bay {
//    bay_id int(8) pk,
//    bay_code varchar2(10),
//    rack_id int(8) fk,
//    bay_name varchar2(50),
//
//    bay_height_in_meter double(12),bay_length_in_meter double(12),
//    bay_width_in_meter double(12),

    private long id;
    private String bayCode;
    private long rowId;
    private String bayName;
    private double bayHeightInMeter;
    private double byWidthInMeter;

    public Bay(long id, String bayCode, long rowId, String bayName, double bayHeightInMeter, double byWidthInMeter) {
        this.id = id;
        this.bayCode = bayCode;
        this.rowId = rowId;
        this.bayName = bayName;
        this.bayHeightInMeter = bayHeightInMeter;
        this.byWidthInMeter = byWidthInMeter;
    }

    public Bay() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getBayCode() {
        return bayCode;
    }

    public void setBayCode(String bayCode) {
        this.bayCode = bayCode;
    }

    public long getRowId() {
        return rowId;
    }

    public void setRowId(long rowId) {
        this.rowId = rowId;
    }

    public String getBayName() {
        return bayName;
    }

    public void setBayName(String bayName) {
        this.bayName = bayName;
    }

    public double getBayHeightInMeter() {
        return bayHeightInMeter;
    }

    public void setBayHeightInMeter(double bayHeightInMeter) {
        this.bayHeightInMeter = bayHeightInMeter;
    }

    public double getByWidthInMeter() {
        return byWidthInMeter;
    }

    public void setByWidthInMeter(double byWidthInMeter) {
        this.byWidthInMeter = byWidthInMeter;
    }
}
