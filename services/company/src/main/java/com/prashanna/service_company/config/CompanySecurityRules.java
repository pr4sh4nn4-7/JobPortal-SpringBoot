package com.prashanna.service_company.config;

import com.prashanna.commonLib.config.security.ServiceSecurityRules;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CompanySecurityRules {

    @Bean
    public ServiceSecurityRules companyRules() {
        return auth -> auth
                .requestMatchers("/api/v1/company/user/my", "/api/v1/company/user/create")
                .hasAnyRole("EMPLOYE", "ADMIN")
                .requestMatchers("/api/v1/company/user/*").permitAll();
    }
}
