package com.wms.setup.infrastucture.config;

import com.wms.setup.domain.service.AuthorizationService;
import com.wms.setup.infrastucture.utils.AuthUtils;
import org.springframework.security.access.PermissionEvaluator;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

import java.io.Serializable;

@Component("featurePermissionEvaluator")
public class FeaturePermissionEvaluator implements PermissionEvaluator {

    private final AuthorizationService authorizationService;

    public FeaturePermissionEvaluator(AuthorizationService authorizationService) {
        this.authorizationService = authorizationService;
    }

    @Override
    public boolean hasPermission(Authentication authentication, Object targetDomainObject, Object permission) {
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