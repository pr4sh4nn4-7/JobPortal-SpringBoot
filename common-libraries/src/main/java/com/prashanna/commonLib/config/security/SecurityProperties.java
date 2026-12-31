package com.prashanna.commonLib.config.security;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

@ConfigurationProperties(prefix = "app.security")
public record SecurityProperties(List<String> publicPaths, String rolesClaim, String jwkSetUri) {

    public SecurityProperties {
        if (publicPaths == null) {
            publicPaths = List.of();
        }
        if (rolesClaim == null) {
            rolesClaim = "role";
        }
        if (jwkSetUri == null) {
            // Your user service. Change it here once for all services.
            jwkSetUri = "http://localhost:8081/.well-known/jwks.json";
        }
    }
}
