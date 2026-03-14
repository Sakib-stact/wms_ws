package com.wms.commons.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FileUploadResponse {   
    private String fileName;      // stored file name (UUID based)
    private String originalName;  // original uploaded file name
    private String filePath;      // relative path stored in DB  e.g. "user-profiles/uuid.jpg"
    private String fileUrl;       // full accessible URL          e.g. "http://host:port/user-ws/files/user-profiles/uuid.jpg"
    private Long fileSizeBytes;
    private String contentType;
}