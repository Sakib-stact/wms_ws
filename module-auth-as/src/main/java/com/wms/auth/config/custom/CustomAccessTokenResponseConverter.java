package com.wms.auth.config.custom;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.oauth2.core.OAuth2AccessToken;
import org.springframework.security.oauth2.core.OAuth2RefreshToken;
import org.springframework.security.oauth2.core.endpoint.OAuth2AccessTokenResponse;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

//@Component
public class CustomAccessTokenResponseConverter implements Converter<OAuth2AccessTokenResponse, Map<String, Object>> {

    @Override
    public Map<String, Object> convert(OAuth2AccessTokenResponse tokenResponse) {
        Map<String, Object> response = new HashMap<>(tokenResponse.getAdditionalParameters());
        OAuth2AccessToken accessToken = tokenResponse.getAccessToken();
        response.put("access_token", accessToken.getTokenValue());
        response.put("token_type", accessToken.getTokenType().getValue());
        response.put("expires_in", accessToken.getExpiresAt().getEpochSecond() - Instant.now().getEpochSecond());

        OAuth2RefreshToken refreshToken1 = tokenResponse.getRefreshToken();
        if(refreshToken1 != null){
            response.put("refresh_token", refreshToken1.getTokenValue());
            response.put("refresh_expires_in", refreshToken1.getExpiresAt().getEpochSecond() - Instant.now().getEpochSecond());
        }


        return response;
    }
}
