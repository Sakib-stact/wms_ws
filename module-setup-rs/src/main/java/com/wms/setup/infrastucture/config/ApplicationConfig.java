package com.wms.setup.infrastucture.config;


import com.wms.setup.application.service.AuthorizationServiceImpl;
import com.wms.setup.domain.service.AuthorizationService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    @Bean
    public AuthorizationService authBean(){
        return new AuthorizationServiceImpl();
    }

}
