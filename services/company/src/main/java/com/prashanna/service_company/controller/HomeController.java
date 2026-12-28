package com.prashanna.service_company.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/company")
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "welcome to company";

    }
}
