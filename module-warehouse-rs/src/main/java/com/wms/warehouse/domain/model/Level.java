package com.wms.warehouse.domain.model;


public class Level {

    private Long levelId;
    private String levelCode;
    private Long bayId;
    private String levelName;
    private int isActive;

    public Level() {
    }

    public Level(long levelId, String levelCode, Long bayId, String levelName, int isActive) {
        this.levelId = levelId;
        this.levelCode = levelCode;
        this.bayId = bayId;
        this.levelName = levelName;
        this.isActive = isActive;
    }

    public Long getLevelId() {
        return levelId;
    }

    public void setLevelId(Long levelId) {
        this.levelId = levelId;
    }

    public String getLevelCode() {
        return levelCode;
    }

    public void setLevelCode(String levelCode) {
        this.levelCode = levelCode;
    }

    public Long getBayId() {
        return bayId;
    }

    public void setBayId(Long bayId) {
        this.bayId = bayId;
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
