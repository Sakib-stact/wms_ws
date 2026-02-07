package com.wms.setup.domain.service;

import java.util.Set;

public interface AuthorizationService {
    boolean hasFeature(Integer companyId, Long userId, String featureCode);
    Set<String> featuresForUser(Integer companyId, Long userId);
}
