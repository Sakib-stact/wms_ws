package com.wms.warehouse.infrastructure.adapter.outbound.persistence.noncompliance.enums;

public enum NonComplianceStatus {

    PENDING(1),
    SENT_TO_QUARANTINE(2),
    SENT_FOR_RETEST(3),
    SENT_TO_REJECT_ZONE(4),
    APPROVED(5),
    REJECTED(6);

    private final int code;

    NonComplianceStatus(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    public static NonComplianceStatus fromCode(int code) {
        for (NonComplianceStatus status : values()) {
            if (status.code == code) return status;
        }
        throw new IllegalArgumentException("Invalid NonCompliance status code: " + code);
    }
}
