package com.wms.warehouse.infrastructure.config;

import com.wms.warehouse.infrastructure.annotations.CreatedAppId;
import jakarta.persistence.PrePersist;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;

import java.lang.reflect.Field;

@Slf4j
public class AppEntityListener {

    @PrePersist
    public void setAppId(Object entity) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !(auth.getPrincipal() instanceof Jwt jwt)) {
            return;
        }
        Long appId = jwt.getClaim("appId");
        if (appId == null) return;

        Class<?> clazz = entity.getClass();
        while (clazz != null) {
            for (Field field : clazz.getDeclaredFields()) {
                if (field.isAnnotationPresent(CreatedAppId.class)) {
                    field.setAccessible(true);
                    try {
                        field.set(entity, appId.intValue());
                    } catch (IllegalAccessException e) {
                        log.error("setAppId: ", e);
                        throw new RuntimeException(e);
                    }
                }
            }
            clazz = clazz.getSuperclass();
        }
    }
}