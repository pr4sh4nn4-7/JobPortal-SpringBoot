package com.prashanna.jobportal.job.controller;

import com.prashanna.commonLib.domain.UserRole;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Job is UP" + UserRole.ROLE_JOB_SEEKER;

    }

}
