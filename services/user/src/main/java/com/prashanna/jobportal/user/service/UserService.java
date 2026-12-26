package com.prashanna.jobportal.user.service;

import java.util.List;

import com.prashanna.commonLib.dto.response.UserResponse;
import com.prashanna.jobportal.user.payload.UpdateUserRequest;

import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

@Service
public interface UserService {

    UserResponse Me(String id);

    UserResponse activateUser(String id);

    List<UserResponse> getAllUsers();

    UserResponse updateProfile(Jwt jwt, UpdateUserRequest req);

    UserResponse getUserById(String id);

    CustomUserPrincipal getPrincipalById(String userId);

    void deleteMe(Jwt jwt);

    // admin actiion
    /*
     * UserResponse suspendUser(String id);
     * 
     * UserResponse activateUser(String id);
     * 
     * UserResponse deleteUser(String id);
     */

}
