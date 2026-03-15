package com.wms.warehouse.domain.model;


public class Level {

    private long levelId;
    private String levelCode;
    private long rowId;
    private String levelName;
    private int isActive;

    public Level(long levelId, String levelCode, long rowId, String levelName, int isActive) {
        this.levelId = levelId;
        this.levelCode = levelCode;
        this.rowId = rowId;
        this.levelName = levelName;
        this.isActive = isActive;
    }

    public Level() {
    }

    public long getLevelId() {
        return levelId;
    }

    public void setLevelId(long levelId) {
        this.levelId = levelId;
    }

    public String getLevelCode() {
        return levelCode;
    }

    public void setLevelCode(String levelCode) {
        this.levelCode = levelCode;
    }

    public long getRowId() {
        return rowId;
    }

    public void setRowId(long rowId) {
        this.rowId = rowId;
    }

    public String getLevelName() {
        return levelName;
    }

    public void setLevelName(String levelName) {
        this.levelName = levelName;
    }

    public int getIsActive() {
        return isActive;
    }

    public void setIsActive(int isActive) {
        this.isActive = isActive;
    }
}
