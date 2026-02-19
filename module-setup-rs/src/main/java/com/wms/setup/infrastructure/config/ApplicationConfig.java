package com.wms.setup.infrastructure.config;


import com.wms.commons.service.AuthorizationService;
import com.wms.setup.application.service.AuthorizationServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    @Bean
    public AuthorizationService authBean(){
        return new AuthorizationServiceImpl();
    }

}
