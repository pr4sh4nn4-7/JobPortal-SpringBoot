package com.prashanna.jobportal.user.payload;

import java.time.Duration;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import lombok.Getter;
import lombok.Setter;

@ConfigurationProperties(prefix = "jwt")
@Getter
@Component
@Setter
public class JwtProperties {

    private Resource privateKey;
    private Resource publicKey;

    private String issuer;
    private Duration expiration;

}
