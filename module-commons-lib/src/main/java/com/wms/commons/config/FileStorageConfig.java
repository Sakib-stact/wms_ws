package com.wms.commons.config;

import com.wms.commons.controller.FileServeController;
import com.wms.commons.service.FileStorageService;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(FileStorageProperties.class)
public class FileStorageConfig {

    @Bean
    public FileStorageService fileStorageService(FileStorageProperties properties) {
        return new FileStorageService(properties);
    }

    @Bean
    public FileServeController fileServeController(FileStorageProperties properties) {
        return new FileServeController(properties);
    }
}