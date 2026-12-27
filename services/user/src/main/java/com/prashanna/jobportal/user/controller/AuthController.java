package com.prashanna.jobportal.user.controller;

import jakarta.validation.Valid;

import com.prashanna.jobportal.user.payload.AuthResponse;
import com.prashanna.jobportal.user.payload.LoginRequest;
import com.prashanna.jobportal.user.payload.SinupRequest;
import com.prashanna.jobportal.user.payload.UserAuthResponse;
import com.prashanna.jobportal.user.service.RedisService;
import com.prashanna.jobportal.user.service.impl.AuthServiceImpl;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController

@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final AuthServiceImpl authServiceImpl;

    @GetMapping("/check")
    public String message() {
        return "auto reload on..";
    }

    @PostMapping("/register")
    public ResponseEntity<UserAuthResponse> registration(@Valid @RequestBody SinupRequest request) {
        AuthResponse res = authServiceImpl.signUp(request);

        ResponseCookie cookie = setResponseCookie(res.getRefreshToken());
        return ResponseEntity.status(HttpStatus.CREATED).header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(new UserAuthResponse(res.getAccessToken(), res.getTitle(), res.getMessage()));

    }

    @PostMapping("/login")
    public ResponseEntity<UserAuthResponse> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse res = authServiceImpl.login(request);
        ResponseCookie cookie = setResponseCookie(res.getRefreshToken());
        return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(new UserAuthResponse(res.getAccessToken(), res.getTitle(), res.getMessage()));

    }

    @GetMapping("/refresh")
    public ResponseEntity<UserAuthResponse> refresh(@CookieValue("refresh-token") String token) {
        AuthResponse auth = authServiceImpl.refresh(token);
        ResponseCookie cookie = setResponseCookie(auth.getRefreshToken());
        return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(new UserAuthResponse(auth.getAccessToken(), null, null));

    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@CookieValue("refresh-token") String token) {
        authServiceImpl.logout(token);

        // maxAge 0 tells the browser to delete the cookie
        ResponseCookie cookie = ResponseCookie.from("refresh-token", "")
                .maxAge(0)
                .httpOnly(true)
                .path("/api/v1/auth")
                .build();
        return ResponseEntity.noContent().header(HttpHeaders.SET_COOKIE, cookie.toString()).build();
    }

    private ResponseCookie setResponseCookie(String token) {
        if (token == null) {
            throw new BadCredentialsException("No token is present or invalid token");
        }
        return ResponseCookie.from("refresh-token", token).maxAge(RedisService.REFRESH_TTL)
                .httpOnly(true)
                .secure(false). // for development purpose only
                sameSite("Lax")
                .path("/api/v1/auth")
                .build();

    }

}
