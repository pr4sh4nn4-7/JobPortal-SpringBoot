package com.prashanna.jobportal.user.service.impl;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import com.google.i18n.phonenumbers.PhoneNumberUtil;
import com.prashanna.commonLib.domain.UserStatus;
import com.prashanna.commonLib.dto.response.UserIdResponse;
import com.prashanna.commonLib.dto.response.UserResponse;
import com.prashanna.jobportal.user.exception.UserNotFoundException;
import com.prashanna.jobportal.user.modal.User;
import com.prashanna.jobportal.user.payload.UpdateUserRequest;
import com.prashanna.jobportal.user.repository.UserRepo;
import com.prashanna.jobportal.user.service.CustomUserPrincipal;
import com.prashanna.jobportal.user.service.RedisService;
import com.prashanna.jobportal.user.service.UserService;
import com.prashanna.jobportal.user.service.mapper.UserMap;
import com.prashanna.jobportal.user.utils.PhoneNumberValidation;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.security.oauth2.jwt.Jwt;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;
    private final PhoneNumberValidation phoneNumberValidation;
    private final RedisService redisService;

    @Override
    public UserResponse Me(String id) {
        return userRepo.findById(id)
                .map(UserMap::userMapToUserResponse)
                .orElseThrow(() -> new UsernameNotFoundException("user not found!!"));

    }

    @Override
    public UserResponse updateProfile(Jwt jwt, UpdateUserRequest req) {
        String id = jwt.getClaim("uid");
        User user = userRepo.findById(id).orElseThrow(() -> new UserNotFoundException("user not found"));
        if (req.getFullName() != null && !req.getFullName().isBlank()) {
            user.setFullname(req.getFullName());

        }

        if (req.getPhone() != null && !req.getPhone().isBlank()) {

            if (!phoneNumberValidation.isValid(req.getPhone())) {
                throw new IllegalArgumentException("Phone number is not valid!!");

            }

            String phone = phoneNumberValidation.format(req.getPhone());
            user.setPhone(phone);
        }

        if (!req.getProfileURL().isBlank() || req.getProfileURL() != null) {
            user.setProfileImage(req.getProfileURL());
        }
        User saveduser = userRepo.save(user);
        return UserMap.userMapToUserResponse(saveduser);
    }

    @Override
    @Transactional
    public UserResponse activateUser(String id) {
        User user = userRepo.findById(id)
                .orElseThrow(() -> new UserNotFoundException("user not found"));

        if (user.getStatus() == UserStatus.SUSPENDED || user.getStatus() == UserStatus.DELETED) {
            user.setStatus(UserStatus.ACTIVE);
            user.setSuspendedAt(null);
            user.setDeletedAt(null);
        }

        User savedUser = userRepo.save(user);
        return UserMap.userMapToUserResponse(savedUser);
    }

    @Override
    public void deleteMe(Jwt jwt) {
        String id = jwt.getClaim("uid");
        User user = userRepo.findById(id).orElse(null);
        if (user == null) {
            return;
        }
        user.setDeletedAt(LocalDateTime.now());
        user.setStatus(UserStatus.DELETED);
        userRepo.save(user);
        redisService.revokeAllSessions(id);

    }

    @Override
    public UserIdResponse getUserById(String id) {
        User user = userRepo.findById(id).orElseThrow(() -> new UserNotFoundException("user not found"));
        if (user.getRole().name().equals("ROLE_ADMIN")) {
            return null;
        }
        return UserIdResponse.builder().URL(user.getProfileImage()).fullName(user.getFullname()).build();

    }

    @Override
    public CustomUserPrincipal getPrincipalById(String userId) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "User not found."));

        return CustomUserPrincipal.from(user);
    }

    @Override
    @Transactional
    public void deleteUser(String id) {
        int result = userRepo.deleteByUserIdAndUpdateDeletedAt(id, LocalDateTime.now(), UserStatus.DELETED);
        if (result != 1) {
            throw new UsernameNotFoundException("Invalid id ");
        }
        redisService.revokeAllSessions(id);
    }

    @Override
    @Transactional
    public void suspendUser(String id) {

        int result = userRepo.suspendByuserId(id, UserStatus.SUSPENDED, LocalDateTime.now(), UserStatus.ACTIVE);
        if (result != 1) {
            throw new UsernameNotFoundException("Invalid id  or already suspended/deleted");
        }
        redisService.revokeAllSessions(id);

    }

    @Override
    public List<UserResponse> getAllUserForAdmin() {
        return userRepo.findAll().stream()
                .map(UserMap::userMapToUserResponse)
                .toList();

    }

    @Override
    public List<UserIdResponse> getAlluser() {
        return userRepo.findAll()
                .stream()
                .map(UserMap::mapToUserIdResponse)
                .toList();

    }

}
