package com.wms.audit.infrastucture.adapter.outbound.persistance.enums;

public enum RecordType {
    BATCH_RECORD,  //Manufacturing batch record
    QC_RESULT,
    COA, //Certificate of Analysis
    DEVIATION, //Deviation report
    CAPA,  //Corrective & Preventive Action
    CHANGE_CONTROL //Change control document
}
