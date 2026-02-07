package com.wms.user.application.service;

import com.wms.user.adapter.outbound.persistence.user.UserRepository;
import com.wms.user.domain.service.AuthorizationService;
import com.wms.user.infrastructure.persistence.jpa.entity.UserEntity;
import lombok.extern.slf4j.Slf4j;

import java.util.HashSet;
import java.util.Set;

@Slf4j
public class AuthorizationServiceImpl implements AuthorizationService {

    private final UserRepository userRepository;

    public AuthorizationServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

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
