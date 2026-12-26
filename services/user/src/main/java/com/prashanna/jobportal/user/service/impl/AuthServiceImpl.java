package com.prashanna.jobportal.user.service.impl;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

import com.prashanna.jobportal.user.service.jwt.*;

import com.prashanna.commonLib.domain.UserRole;
import com.prashanna.commonLib.domain.UserStatus;
import com.prashanna.commonLib.dto.response.UserResponse;
import com.prashanna.jobportal.user.exception.UserAlreadyExistException;
import com.prashanna.jobportal.user.modal.User;
import com.prashanna.jobportal.user.payload.AuthResponse;
import com.prashanna.jobportal.user.payload.LoginRequest;
import com.prashanna.jobportal.user.payload.RefreshToken;
import com.prashanna.jobportal.user.payload.SinupRequest;
import com.prashanna.jobportal.user.repository.UserRepo;
import com.prashanna.jobportal.user.service.AuthService;
import com.prashanna.jobportal.user.service.CustomUserPrincipal;
import com.prashanna.jobportal.user.service.RedisService;
import com.prashanna.jobportal.user.service.mapper.UserMap;
import com.prashanna.jobportal.user.utils.InputNormalization;
import com.prashanna.jobportal.user.utils.PhoneNumberValidation;
import com.prashanna.jobportal.user.utils.RefreshTokenUtils;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.json.JsonMapper;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final PhoneNumberValidation phoneNumberValidation;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final RefreshTokenImpl refreshTokenImpl;
    private final RefreshTokenUtils refreshTokenUtils;
    private final UserServiceImpl userServiceImpl;
    private final RedisService redisService;
    private final JsonMapper mapper;

    @Override
    public AuthResponse login(LoginRequest req) {

        try {
            Authentication auth = authenticationManager
                    .authenticate(new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword()));

            CustomUserPrincipal principal = (CustomUserPrincipal) auth.getPrincipal();
            String token = jwtService.generateJwt(principal);
            String rtoken = refreshTokenImpl.setRefreshToken(principal.id());

            AuthResponse res = new AuthResponse(token, rtoken, "SUCCESS", "login successfull");
            return res;
        } catch (DisabledException e) {
            log.info("Account suspended or deleted : {}", e.getMessage());
            throw new BadCredentialsException("Invalid user or password");

        } catch (BadCredentialsException e) {
            throw new BadCredentialsException("Invalid user or password");
        }

    }

    @Override
    public AuthResponse signUp(SinupRequest req) {

        if (userRepo.existsByEmailIgnoreCase(req.getEmail())) {
            throw new UserAlreadyExistException("user already exist!!");
        }
        String email = InputNormalization.nomalizeEmail(req.getEmail());
        String fullName = InputNormalization.normalizeName(req.getFullName());

        User user = new User();
        user.setEmail(email);
        String hashedPassword = passwordEncoder.encode(req.getPassword());

        UserRole role = UserMap.mapToUserRole(req.getRole());

        user.setPassword(hashedPassword);
        user.setStatus(UserStatus.ACTIVE);
        user.setRole(role);
        if (!phoneNumberValidation.isValid(req.getPhone())) {
            throw new IllegalArgumentException("Phone number is not valid!!");

        }

        String phone = phoneNumberValidation.format(req.getPhone());
        user.setPhone(phone);
        user.setFullname(fullName);
        user.setLastLong(LocalDateTime.now());
        User savedUser = userRepo.save(user);
        CustomUserPrincipal principal = CustomUserPrincipal.from(savedUser);
        String token = jwtService.generateJwt(principal);

        String rtoken = refreshTokenImpl.setRefreshToken(principal.id());
        UserResponse res = UserMap.userMapToUserResponse(savedUser);
        return new AuthResponse(token, rtoken, "Welcome to Job dik", "registration successfull");
    }

    public AuthResponse refresh(String token) {
        RefreshToken rtoken = refreshTokenImpl.validateRefreshToken(token);
        String hashedtoken = refreshTokenUtils.hashToken(token);
        String oldkey = RefreshTokenImpl.PREFIX + hashedtoken;
        if (rtoken == null) {

            throw new BadCredentialsException("Refresh token is invalid or expired");

        }
        CustomUserPrincipal user = userServiceImpl.getPrincipalById(rtoken.userId());

        String accessToken = jwtService.generateJwt(user);
        String reftoken = refreshTokenUtils.generateRefreshToken();
        RefreshToken newvalue = new RefreshToken(user.id(), UUID.randomUUID().toString(), Instant.now());
        String newkey = RefreshTokenImpl.PREFIX + refreshTokenUtils.hashToken(token);
        Long result = redisService.rotateRefreshToken(oldkey, newkey, mapper.writeValueAsString(newvalue),
                Duration.ofDays(7));

        if (result == null || result != 1L) {

            throw new BadCredentialsException("Refresh token is invalid or expired");

        }

        return new AuthResponse(accessToken, reftoken, null, null);
    }

}
