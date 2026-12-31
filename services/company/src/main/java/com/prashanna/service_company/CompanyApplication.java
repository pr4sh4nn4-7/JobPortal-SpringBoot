package com.prashanna.service_company;

import com.prashanna.commonLib.config.RestAccessDeniedHandler;
import com.prashanna.commonLib.config.RestAtuthenticationEntryHandler;
import com.prashanna.commonLib.config.security.EnableCommonSecurity;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;

@Import({ RestAccessDeniedHandler.class, RestAtuthenticationEntryHandler.class })
@SpringBootApplication
@EnableCommonSecurity
public class CompanyApplication {

    public static void main(String[] args) {
        SpringApplication.run(CompanyApplication.class, args);
    }

}
