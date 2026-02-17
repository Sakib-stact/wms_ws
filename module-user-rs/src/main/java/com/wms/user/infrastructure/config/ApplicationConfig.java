package com.wms.user.infrastructure.config;

import com.wms.commons.service.AuthorizationService;
import com.wms.user.infrastructure.adapter.outbound.persistence.user.repo.UserRepository;
import com.wms.user.application.service.AuthorizationServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    @Bean
    public AuthorizationService authBean(UserRepository userRepository){
        return new AuthorizationServiceImpl(userRepository);
    }

}
