package com.prashanna.jobportal.user;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication(scanBasePackages = {
        "com.prashanna.jobportal.user",
        "com.prashanna.commonLib"
})
@ConfigurationPropertiesScan
public class UserApplication {

    public static void main(String[] args) {

        System.out.println("Working directory: "
                + System.getProperty("user.dir"));
        SpringApplication.run(UserApplication.class, args);
    }

}
