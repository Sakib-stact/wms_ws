package com.wms.user.infrastructure.config;

import com.wms.user.adapter.outbound.persistence.user.UserRepository;
import com.wms.user.application.service.AuthorizationServiceImpl;
import com.wms.user.domain.service.AuthorizationService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    @Bean
    public AuthorizationService authBean(UserRepository userRepository){
        return new AuthorizationServiceImpl(userRepository);
    }

}
