package com.prashanna.jobportal.user.controller;

import java.util.Map;

import com.prashanna.jobportal.user.service.jwt.JwksService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/.well-known")
@RequiredArgsConstructor
public class JwksController {

    private final JwksService jwksService;

    @GetMapping("/jwks.json")
    public Map<String, Object> getJwks() {
        return jwksService.getJwks();
    }
}
