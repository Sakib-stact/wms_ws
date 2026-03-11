//package com.wms.gateway.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.web.server.ServerHttpSecurity;
//import org.springframework.security.web.server.SecurityWebFilterChain;
//import org.springframework.web.cors.CorsConfiguration;
//import org.springframework.web.cors.reactive.CorsConfigurationSource;
//import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;
//
//import java.util.Arrays;
//import java.util.List;
//
//@Configuration
//public class SecurityConfig {
//
//    private static final String[] AUTH_WHITELIST = {
//            "/swagger-resources",
//            "/swagger-resources/**",
//            "/configuration/ui",
//            "/configuration/security",
//            "/swagger-ui.html",
//            "/webjars/**",
//            "/v3/api-docs/**",
//            "/swagger-ui/**",
//            "/favicon.ico",
//            "/setup-ws/v3/api-docs",
//            "/user-ws/v3/api-docs",
//            "/report-ws/v3/api-docs",
//            "/auth-ws/**",
//            "/error/**",
//            "/setup-ws/ping"
//    };
//
//    @Bean
//    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
//        http.authorizeExchange(exchanges -> exchanges
//                        .pathMatchers("/hello/**").hasAnyAuthority("ROLE_USER", "ROLE_ADMIN")
//                        .pathMatchers("/auth-ws/oauth2/token").permitAll()
//                        .pathMatchers("/chat-ws/**").permitAll()
//                        .pathMatchers(AUTH_WHITELIST).permitAll()
//                        .anyExchange().permitAll()
//                ) .oauth2ResourceServer(oauth2 -> oauth2.jwt(Customizer.withDefaults()))
//                .csrf(ServerHttpSecurity.CsrfSpec::disable)
//                .cors(c -> c.configurationSource(exchange -> corsConfigurationSource().getCorsConfiguration(exchange)));
//
//        return http.build();
//    }
//
//    private CorsConfigurationSource corsConfigurationSource() {
//        CorsConfiguration configuration = new CorsConfiguration();
//        configuration.setAllowedOrigins(List.of("*"));
//        configuration.setAllowedMethods(Arrays.asList("GET","POST", "OPTIONS", "DELETE", "PUT", "PATCH"));
//        configuration.setAllowedHeaders(List.of("*"));
//        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
//        source.registerCorsConfiguration("/**", configuration);
//        return source;
//    }
//
//}

package com.wms.gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.reactive.CorsConfigurationSource;
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;

import java.util.Arrays;
import java.util.List;

@Configuration
public class SecurityConfig {

    private static final String[] AUTH_WHITELIST = {
            // Swagger UI assets (served by gateway itself)
            "/swagger-resources",
            "/swagger-resources/**",
            "/configuration/ui",
            "/configuration/security",
            "/swagger-ui.html",
            "/webjars/**",
            "/swagger-ui/**",
            "/favicon.ico",
            "/error/**",

            // Gateway's own OpenAPI docs
            "/v3/api-docs",
            "/v3/api-docs/**",

            // Every downstream service's OpenAPI docs — ALL must be listed
            // so the Swagger UI aggregator at the gateway can fetch them
            "/user-ws/v3/api-docs",
            "/audit-ws/v3/api-docs",
            "/notification-ws/v3/api-docs",
            "/setup-ws/v3/api-docs",
            "/warehouse-ws/v3/api-docs",
            "/report-ws/v3/api-docs",

            // Auth server — token endpoint + all OIDC discovery endpoints
            "/auth-ws/**",

            // Health/ping endpoints
            "/setup-ws/ping",
            "/user-ws/actuator/health",
    };

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
        http.authorizeExchange(exchanges -> exchanges
                        .pathMatchers("/auth-ws/oauth2/token").permitAll()
                        .pathMatchers("/chat-ws/**").permitAll()
                        .pathMatchers(AUTH_WHITELIST).permitAll()
                        .anyExchange().permitAll()
                )
                .oauth2ResourceServer(oauth2 -> oauth2.jwt(Customizer.withDefaults()))
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .cors(c -> c.configurationSource(exchange ->
                        corsConfigurationSource().getCorsConfiguration(exchange)));

        return http.build();
    }

    private CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of("*"));
        configuration.setAllowedMethods(
                Arrays.asList("GET", "POST", "OPTIONS", "DELETE", "PUT", "PATCH"));
        configuration.setAllowedHeaders(List.of("*"));
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}
