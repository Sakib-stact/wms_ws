package com.wms.commons.dto;

import lombok.Getter;

@Getter
public enum FileType {

    // User module
    USER_PROFILE_IMAGE("user-profiles", 5L, new String[]{"jpg", "jpeg", "png", "webp"}),

    // Warehouse module (future use)
    PRODUCT_IMAGE("product-images", 5L, new String[]{"jpg", "jpeg", "png", "webp"}),
    RECEIVING_DOC("receiving-docs", 20L, new String[]{"pdf", "jpg", "jpeg", "png"}),
    DELIVERY_DOC("delivery-docs", 20L, new String[]{"pdf", "jpg", "jpeg", "png"}),

    // Setup module (future use)
    COMPANY_LOGO("company-logos", 2L, new String[]{"jpg", "jpeg", "png", "svg"}),

    // Report module (future use)
    REPORT_ATTACHMENT("report-attachments", 50L, new String[]{"pdf", "xlsx", "xls", "csv"}),

    // General
    GENERAL_ATTACHMENT("attachments", 20L, new String[]{"pdf", "jpg", "jpeg", "png", "xlsx", "docx"});

    private final String folder;         // subfolder name under upload-dir
    private final Long maxSizeMb;        // max file size in MB
    private final String[] allowedExts;  // allowed extensions

    FileType(String folder, Long maxSizeMb, String[] allowedExts) {
        this.folder = folder;
        this.maxSizeMb = maxSizeMb;
        this.allowedExts = allowedExts;
    }
}