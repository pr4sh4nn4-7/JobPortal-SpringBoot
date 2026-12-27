package com.prashanna.jobportal.user.service.impl;

import java.time.Instant;
import java.util.UUID;

import com.prashanna.jobportal.user.payload.RefreshToken;
import com.prashanna.jobportal.user.service.RedisService;
import com.prashanna.jobportal.user.service.RefreshTokenService;
import com.prashanna.jobportal.user.service.jwt.JwtService;
import com.prashanna.jobportal.user.utils.RefreshTokenUtils;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RefreshTokenImpl implements RefreshTokenService {
    private final RefreshTokenUtils refreshTokenUtils;
    private final RedisService redisService;
    public final static String PREFIX = "refresh-token:";
    private final JwtService jwtService;
    private final UserServiceImpl userServiceImpl;

    @Override
    public String setRefreshToken(String userId) {
        String token = refreshTokenUtils.generateRefreshToken();
        RefreshToken rt = new RefreshToken(userId, UUID.randomUUID().toString(), Instant.now());
        String hashedToken = refreshTokenUtils.hashToken(token);
        String key = PREFIX + hashedToken;
        // add to the user's list first, so no token is ever missing from it
        redisService.addUserSession(userId, hashedToken);
        redisService.setToRedis(key, rt);
        return token;
    }

    @Override
    public RefreshToken validateRefreshToken(String refreshToken) {

        if (refreshToken == null || refreshToken.isBlank()) {
            throw new BadCredentialsException("Invalid refresh token.");
        }

        String hashedToken = refreshTokenUtils.hashToken(refreshToken);
        String key = PREFIX + hashedToken;

        RefreshToken data = redisService.getFromRedis(key)
                .orElseThrow(() -> new BadCredentialsException(
                        "Refresh token is invalid or expired. Please log in again."));
        return data;
    }

}
