package com.wms.notification.application.service;


import com.wms.commons.service.AuthorizationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
@Slf4j
public class AuthorizationServiceImpl implements AuthorizationService {

    @Override
    public boolean hasFeature(Integer companyId, Long userId, String featureCode) {
        return featuresForUser(companyId, userId).contains(featureCode);
    }

    @Override
    public Set<String> featuresForUser(Integer companyId, Long userId) {
        //UserEntity user = userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("User not found"));
        Set<String> features = new HashSet<>();
        features.add("VIEW_DEPT"); // Need to dynamic permission from DB
        return features;
    }
}
