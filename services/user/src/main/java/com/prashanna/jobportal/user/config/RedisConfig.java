package com.prashanna.jobportal.user.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import tools.jackson.databind.json.JsonMapper;

@Configuration
public class RedisConfig {
    @Bean
    JsonMapper mapper() {
        return JsonMapper.builder().build();

    }

}
