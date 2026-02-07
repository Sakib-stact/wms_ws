package com.wms.user.infrastructure.config;

import com.wms.user.domain.service.AuthorizationService;
import com.wms.user.infrastructure.utils.AuthUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.PermissionEvaluator;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

import java.io.Serializable;
@Slf4j
@Component("featurePermissionEvaluator")
public class FeaturePermissionEvaluator implements PermissionEvaluator {

    private final AuthorizationService authorizationService;

    public FeaturePermissionEvaluator(AuthorizationService authorizationService) {
        this.authorizationService = authorizationService;
    }

    @Override
    public boolean hasPermission(Authentication authentication, Object targetDomainObject, Object permission) {
        log.info("--------hasPermission--------");
        if (authentication == null || !(authentication.getPrincipal() instanceof Jwt jwt)) {
            return false;
        }

        Long currentUserId = AuthUtils.getCurrentUserId();
        Integer currentCompanyId = AuthUtils.getCurrentCompanyId();
        Integer departmentId = AuthUtils.getCurrentDepartmentId();
        String featureCode = permission != null ? permission.toString() : null;

        if (currentUserId == 0 || currentCompanyId == 0 || featureCode == null) {
            return false;
        }

        return authorizationService.hasFeature(currentCompanyId, currentUserId, featureCode);
    }

    @Override
    public boolean hasPermission(Authentication authentication, Serializable targetId, String targetType, Object permission) {
        return hasPermission(authentication, null, permission);
    }

    public boolean hasFeature(Authentication authentication, String featureCode) {
        return hasPermission(authentication, null, featureCode);
    }

}