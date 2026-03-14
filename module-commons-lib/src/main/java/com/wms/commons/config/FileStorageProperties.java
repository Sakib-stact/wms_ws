package com.wms.commons.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "file")
public class FileStorageProperties {

    /**
     * Absolute path where files are stored on disk.
     * Dev:    C:/wms-uploads
     * Docker: /app/uploads
     */
    private String uploadDir;

    /**
     * Base URL used to build the public file access URL.
     * This should point to the service's own base URL + context path.
     * Example: http://localhost:8880/user-ws
     * The FileServeController will handle: GET /files/{type}/{filename}
     */
    private String baseUrl;
}