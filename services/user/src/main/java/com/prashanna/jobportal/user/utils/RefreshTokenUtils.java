package com.prashanna.jobportal.user.utils;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

import org.springframework.stereotype.Component;

@Component
public class RefreshTokenUtils {
    private final SecureRandom random = new SecureRandom();

    public String generateRefreshToken() {
        byte[] rbyte = new byte[128];
        random.nextBytes(rbyte);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(rbyte);
    }

    public String hashToken(String token) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            byte[] hash = digest.digest(
                    token.getBytes(StandardCharsets.UTF_8));

            return Base64.getUrlEncoder()
                    .withoutPadding()
                    .encodeToString(hash);

        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(
                    "SHA-256 algorithm is not available", e);
        }

    }

}
