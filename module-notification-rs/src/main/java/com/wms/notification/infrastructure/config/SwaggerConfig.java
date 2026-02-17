package com.wms.notification.infrastructure.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.*;
import io.swagger.v3.oas.models.servers.Server;
import jakarta.servlet.ServletContext;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Map;

@Configuration
public class SwaggerConfig {

    private static final String OAUTH_SCHEME = "auth";

    @Value("${spring.security.oauth2.resourceserver.jwt.issuer-uri}")
    String authURL;

    @Value("${spring.profiles.active}")
    private String activeProfile;

    @Bean
    public OpenAPI openAPI(ServletContext servletContext) {
        String prefix = "";
        if("prod".equals(activeProfile)){
            prefix = "/";
        }
        return new OpenAPI()
                .servers(List.of(new Server().url(prefix + servletContext.getContextPath())))
                .addSecurityItem(new SecurityRequirement()
                        .addList(OAUTH_SCHEME))
                .components(new Components()
                        .addSecuritySchemes(OAUTH_SCHEME, createOAuthScheme()))
                .addSecurityItem(new SecurityRequirement().addList(OAUTH_SCHEME))
                .info(new Info().title("WMS - notification API")
                        .description("All notification related api")
                        .version("1.0.1").contact(new Contact().name("Md. Akramul Hasan")
                                .email( "akramul@atilimited.net").url("akramul@atilimited.net"))
                        .license(new License().name("Commercial License")
                                .url("API license URL")));
    }

    private SecurityScheme createOAuthScheme() {
        return new SecurityScheme().type(SecurityScheme.Type.OAUTH2).flows(createOAuthFlows());
    }

    private OAuthFlows createOAuthFlows() {
        final var oauthFlow = new OAuthFlow()
                .authorizationUrl(authURL + "/oauth2/token" )
                .refreshUrl(authURL + "/oauth2/token")
                .tokenUrl(authURL + "/oauth2/token")
                .scopes(new Scopes().addString("profile", "profile"))
                .extensions(Map.of("grant_type", "password"));
        return new OAuthFlows().password(oauthFlow);
    }


}
