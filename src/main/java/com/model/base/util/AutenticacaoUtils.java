package com.model.base.util;

import lombok.experimental.UtilityClass;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;

@UtilityClass
public class AutenticacaoUtils {
    public static String getUsername(Authentication authentication){
        return ((JwtAuthenticationToken) authentication).getTokenAttributes().get("preferred_username").toString();
    }
}
