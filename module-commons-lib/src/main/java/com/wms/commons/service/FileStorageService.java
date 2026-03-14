package com.wms.commons.service;


import com.wms.commons.config.FileStorageProperties;
import com.wms.commons.dto.FileUploadResponse;
import com.wms.commons.dto.FileType;
import com.wms.commons.exception.FileValidationException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
public class FileStorageService {

    private final FileStorageProperties properties;

    /**
     * Save a file to disk and return metadata.
     *
     * @param file     the uploaded file
     * @param fileType the category (determines subfolder + validation rules)
     * @return FileUploadResponse with path and URL
     */
    public FileUploadResponse save(MultipartFile file, FileType fileType) {
        validate(file, fileType);

        String ext       = getExtension(file.getOriginalFilename());
        String fileName  = UUID.randomUUID() + "." + ext;
        String subFolder = fileType.getFolder();

        Path targetDir = Paths.get(properties.getUploadDir(), subFolder);
        Path targetPath = targetDir.resolve(fileName);

        try {
            Files.createDirectories(targetDir);
            Files.copy(file.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            log.error("Failed to save file: {}", e.getMessage());
            throw new FileValidationException("Failed to store file: " + e.getMessage());
        }

        String relPath = subFolder + "/" + fileName;
        String fileUrl = properties.getBaseUrl() + "/files/" + relPath;

        log.info("File saved: {}", targetPath);

        return FileUploadResponse.builder()
                .fileName(fileName)
                .originalName(file.getOriginalFilename())
                .filePath(relPath)
                .fileUrl(fileUrl)
                .fileSizeBytes(file.getSize())
                .contentType(file.getContentType())
                .build();
    }

    /**
     * Delete a previously stored file by its relative path.
     *
     * @param relPath e.g. "user-profiles/uuid.jpg"
     */
    public void delete(String relPath) {
        if (relPath == null || relPath.isBlank()) return;
        try {
            Path path = Paths.get(properties.getUploadDir(), relPath);
            Files.deleteIfExists(path);
            log.info("File deleted: {}", path);
        } catch (IOException e) {
            log.warn("Could not delete file {}: {}", relPath, e.getMessage());
        }
    }

    /**
     * Build the public URL for an already-stored relative path.
     */
    public String buildUrl(String relPath) {
        if (relPath == null || relPath.isBlank()) return null;
        return properties.getBaseUrl() + "/files/" + relPath;
    }

    // -------------------------------------------------------------------------
    // Private helpers
    // -------------------------------------------------------------------------

    private void validate(MultipartFile file, FileType fileType) {
        if (file == null || file.isEmpty())
            throw new FileValidationException("File is empty");

        long maxBytes = fileType.getMaxSizeMb() * 1024 * 1024;
        if (file.getSize() > maxBytes)
            throw new FileValidationException(
                    "File size exceeds limit of " + fileType.getMaxSizeMb() + " MB");

        String ext = getExtension(file.getOriginalFilename()).toLowerCase();
        boolean allowed = Arrays.asList(fileType.getAllowedExts()).contains(ext);
        if (!allowed)
            throw new FileValidationException(
                    "File type '." + ext + "' is not allowed for " + fileType.name()
                            + ". Allowed: " + Arrays.toString(fileType.getAllowedExts()));
    }

    private String getExtension(String filename) {
        if (filename == null || !filename.contains("."))
            throw new FileValidationException("File has no extension");
        return filename.substring(filename.lastIndexOf('.') + 1).toLowerCase();
    }
}