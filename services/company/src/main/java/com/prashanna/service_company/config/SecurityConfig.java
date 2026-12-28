package com.prashanna.service_company.config;

import com.prashanna.commonLib.config.RestAccessDeniedHandler;
import com.prashanna.commonLib.config.RestAtuthenticationEntryHandler;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtValidators;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@Import({ RestAccessDeniedHandler.class, RestAtuthenticationEntryHandler.class })
public class SecurityConfig {

    private final RestAccessDeniedHandler restAccessDeniedHandler;
    private final RestAtuthenticationEntryHandler restAtuthenticationEntryHandler;

    public SecurityConfig(RestAccessDeniedHandler restAccessDeniedHandler,
            RestAtuthenticationEntryHandler restAtuthenticationEntryHandler) {
        this.restAccessDeniedHandler = restAccessDeniedHandler;
        this.restAtuthenticationEntryHandler = restAtuthenticationEntryHandler;

    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) {
        http
                .authorizeHttpRequests(req -> {
                    req.requestMatchers("/api/v1/company/**")
                            .authenticated();
                }).csrf(csrf -> csrf.disable())
                .formLogin(form -> form.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .exceptionHandling(ex -> {
                    ex.accessDeniedHandler(restAccessDeniedHandler);
                    ex.authenticationEntryPoint(restAtuthenticationEntryHandler);
                })
                .oauth2ResourceServer(

                        oauth -> {
                            oauth.jwt(jwt -> Customizer.withDefaults());
                        })

        ;

        return http.build();

    }

    @Bean
    JwtDecoder jwtDecoder(@Value("${jwt.secret.verify-url}") String publicKeyUrl,
            @Value("${jwt.secret.issuer}") String issuer) {
        NimbusJwtDecoder decoder = NimbusJwtDecoder.withJwkSetUri(publicKeyUrl).build();
        decoder.setJwtValidator(JwtValidators.createDefaultWithIssuer(issuer));
        return decoder;

    }

    @Bean
    JwtAuthenticationConverter jwtAuthenticationConverter() {
        var roles = new JwtGrantedAuthoritiesConverter();
        roles.setAuthoritiesClaimName("role");
        var converter = new JwtAuthenticationConverter();
        converter.setJwtGrantedAuthoritiesConverter(roles);
        return converter;

    }
}
