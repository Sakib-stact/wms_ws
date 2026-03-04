package com.wms.warehouse.infrastructure.config;

import com.wms.warehouse.infrastructure.annotations.CreatedDepartmentId;
import jakarta.persistence.PrePersist;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;

import java.lang.reflect.Field;

@Slf4j
public class DepartmentEntityListener {

    @PrePersist
    public void setDepartmentId(Object entity) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !(auth.getPrincipal() instanceof Jwt jwt)) {
            return;
        }
        Long companyId = jwt.getClaim("departmentId");
        if (companyId == null) return;
        Class<?> clazz = entity.getClass();
        while (clazz != null) {
            for (Field field : clazz.getDeclaredFields()) {
                if (field.isAnnotationPresent(CreatedDepartmentId.class)) {
                    field.setAccessible(true);
                    try {
                        field.set(entity, companyId.intValue());
                    } catch (IllegalAccessException e) {
                        log.error("setDepartmentId: ", e);
                        throw new RuntimeException(e);
                    }
                }
            }
            clazz = clazz.getSuperclass();
        }
    }
}
