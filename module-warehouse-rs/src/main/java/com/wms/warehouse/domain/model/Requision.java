package com.wms.warehouse.domain.model;

import java.time.Instant;

public class Requision {
    private int reqId;
    private String reqNo;
    private long materialId;
    private double reqQty;
    private int uomId;
    private Instant prefRcvDate;
    private int prefManufactureId;
    private int prefCountryId;
    private String additionalNote;
    private int lastStatus;

    public Requision(String reqNo, int reqId, long materialId, double reqQty, int uomId, Instant prefRcvDate, int prefCountryId, int prefManufactureId, String additionalNote, int lastStatus) {
        this.reqNo = reqNo;
        this.reqId = reqId;
        this.materialId = materialId;
        this.reqQty = reqQty;
        this.uomId = uomId;
        this.prefRcvDate = prefRcvDate;
        this.prefCountryId = prefCountryId;
        this.prefManufactureId = prefManufactureId;
        this.additionalNote = additionalNote;
        this.lastStatus = lastStatus;
    }

    public Requision() {
    }

    public int getReqId() {
        return reqId;
    }

    public void setReqId(int reqId) {
        this.reqId = reqId;
    }

    public String getReqNo() {
        return reqNo;
    }

    public void setReqNo(String reqNo) {
        this.reqNo = reqNo;
    }

    public long getMaterialId() {
        return materialId;
    }

    public void setMaterialId(long materialId) {
        this.materialId = materialId;
    }

    public double getReqQty() {
        return reqQty;
    }

    public void setReqQty(double reqQty) {
        this.reqQty = reqQty;
    }

    public int getUomId() {
        return uomId;
    }

    public void setUomId(int uomId) {
        this.uomId = uomId;
    }

    public Instant getPrefRcvDate() {
        return prefRcvDate;
    }

    public void setPrefRcvDate(Instant prefRcvDate) {
        this.prefRcvDate = prefRcvDate;
    }

    public int getPrefCountryId() {
        return prefCountryId;
    }

    public void setPrefCountryId(int prefCountryId) {
        this.prefCountryId = prefCountryId;
    }

    public int getPrefManufactureId() {
        return prefManufactureId;
    }

    public void setPrefManufactureId(int prefManufactureId) {
        this.prefManufactureId = prefManufactureId;
    }

    public String getAdditionalNote() {
        return additionalNote;
    }

    public void setAdditionalNote(String additionalNote) {
        this.additionalNote = additionalNote;
    }

    public int getLastStatus() {
        return lastStatus;
    }

    public void setLastStatus(int lastStatus) {
        this.lastStatus = lastStatus;
    }

//    req_id int(14) pk,
//    req_no varchar2(20),
//    material_id long(14) fk,
//    req_qty double(14),
//    uom_id. int(8) fk,
//    priority_id int(8) fk,
//    pref_rcv_date  datetime utc,
//    pref_manufacture_id int(8) fk,
//    pref_country_id int(8) fk,
//    aditional_note  varchar2(1000),
//    last_status int(2)
}
