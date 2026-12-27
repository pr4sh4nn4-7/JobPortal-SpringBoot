package com.prashanna.jobportal.user.controller;

import java.util.List;

import com.prashanna.commonLib.dto.response.UserIdResponse;
import com.prashanna.commonLib.dto.response.UserResponse;
import com.prashanna.jobportal.user.payload.UpdateUserRequest;
import com.prashanna.jobportal.user.service.impl.UserServiceImpl;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private final UserServiceImpl userServiceImpl;

    @GetMapping("/me")
    public UserResponse Me(@AuthenticationPrincipal Jwt jwt) {
        String id = jwt.getClaim("uid");

        UserResponse res = userServiceImpl.Me(id);
        return res;

    }

    @GetMapping("/{uid}")
    public UserIdResponse getById(@PathVariable("uid") String id) {

        UserIdResponse res = userServiceImpl.getUserById(id);
        return res;

    }

    @PostMapping("/update-profile")
    public ResponseEntity<UserResponse> updateProfile(@AuthenticationPrincipal Jwt jwt,
            @RequestBody UpdateUserRequest req) {
        UserResponse res = userServiceImpl.updateProfile(jwt, req);
        return ResponseEntity.ok().body(res);

    }

    @GetMapping("/users")
    public ResponseEntity<List<UserIdResponse>> getAlluser() {
        return ResponseEntity.ok().body(userServiceImpl.getAlluser());

    }

}
