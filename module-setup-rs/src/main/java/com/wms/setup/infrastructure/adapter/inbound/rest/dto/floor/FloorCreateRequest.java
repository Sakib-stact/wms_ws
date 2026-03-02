package com.wms.setup.infrastructure.adapter.inbound.rest.dto.floor;

import com.wms.setup.infrastructure.adapter.outbound.persistence.building.entity.BuildingEntity;

public class FloorCreateRequest {
    private String floorCode;
    private long buildingId;
    private String floorName;
    private double floorLengthInMeter;
    private double floorWidthInMeter;
    private double floorHeightInMeter;
    private double usableAreaInSqm;
    private int isActive;

    public FloorCreateRequest(String floorCode, int buildingId, String floorName, double floorLengthInMeter, double floorHeightInMeter, double floorWidthInMeter, double usableAreaInSqm, int isActive) {
        this.floorCode = floorCode;
        this.buildingId = buildingId;
        this.floorName = floorName;
        this.floorLengthInMeter = floorLengthInMeter;
        this.floorHeightInMeter = floorHeightInMeter;
        this.floorWidthInMeter = floorWidthInMeter;
        this.usableAreaInSqm = usableAreaInSqm;
        this.isActive = isActive;
    }

    public FloorCreateRequest() {
    }

    public String getFloorCode() {
        return floorCode;
    }

    public void setFloorCode(String floorCode) {
        this.floorCode = floorCode;
    }

    public long getBuildingId() {
        return buildingId;
    }

    public void setBuildingId(long buildingId) {
        this.buildingId = buildingId;
    }

    public String getFloorName() {
        return floorName;
    }

    public void setFloorName(String floorName) {
        this.floorName = floorName;
    }

    public double getFloorLengthInMeter() {
        return floorLengthInMeter;
    }

    public void setFloorLengthInMeter(double floorLengthInMeter) {
        this.floorLengthInMeter = floorLengthInMeter;
    }

    public double getFloorWidthInMeter() {
        return floorWidthInMeter;
    }

    public void setFloorWidthInMeter(double floorWidthInMeter) {
        this.floorWidthInMeter = floorWidthInMeter;
    }

    public double getFloorHeightInMeter() {
        return floorHeightInMeter;
    }

    public void setFloorHeightInMeter(double floorHeightInMeter) {
        this.floorHeightInMeter = floorHeightInMeter;
    }

    public double getUsableAreaInSqm() {
        return usableAreaInSqm;
    }

    public void setUsableAreaInSqm(double usableAreaInSqm) {
        this.usableAreaInSqm = usableAreaInSqm;
    }

    public int getIsActive() {
        return isActive;
    }

    public void setIsActive(int isActive) {
        this.isActive = isActive;
    }
}
