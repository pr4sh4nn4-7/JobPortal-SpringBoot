package com.prashanna.jobportal.user.service;

import java.util.List;

import com.prashanna.commonLib.dto.response.UserIdResponse;
import com.prashanna.commonLib.dto.response.UserResponse;
import com.prashanna.jobportal.user.payload.UpdateUserRequest;

import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

@Service
public interface UserService {

    UserResponse Me(String id);

    UserResponse activateUser(String id);

    UserResponse updateProfile(Jwt jwt, UpdateUserRequest req);

    UserIdResponse getUserById(String id);

    List<UserIdResponse> getAlluser();

    CustomUserPrincipal getPrincipalById(String userId);

    void deleteMe(Jwt jwt);

    // admin actiion
    List<UserResponse> getAllUserForAdmin();

    void suspendUser(String id);

    void deleteUser(String id);

}
