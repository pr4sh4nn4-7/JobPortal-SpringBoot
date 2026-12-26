package com.prashanna.jobportal.user.service;

import com.prashanna.jobportal.user.payload.AuthResponse;
import com.prashanna.jobportal.user.payload.LoginRequest;
import com.prashanna.jobportal.user.payload.SinupRequest;

import org.springframework.stereotype.Component;

@Component
public interface AuthService {
    AuthResponse signUp(SinupRequest req);

    AuthResponse login(LoginRequest req);

}
