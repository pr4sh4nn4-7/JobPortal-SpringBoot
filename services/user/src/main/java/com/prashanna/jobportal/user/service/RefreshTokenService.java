package com.prashanna.jobportal.user.service;

import com.prashanna.jobportal.user.payload.RefreshToken;

import org.springframework.stereotype.Service;

@Service
public interface RefreshTokenService {
    String setRefreshToken(String userId);

    RefreshToken validateRefreshToken(String token);

}
