package com.wms.notification.infrastructure.config;

import com.wms.commons.config.BaseResourceServerSecurityConfig;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@Configuration
@EnableMethodSecurity
public class SecurityConfig extends BaseResourceServerSecurityConfig {
}