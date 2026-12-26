package com.prashanna.commonLib.dto.response;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.prashanna.commonLib.domain.UserRole;
import com.prashanna.commonLib.domain.UserStatus;

import lombok.Data;

@Data
@JsonPropertyOrder({
        "id",
        "fullName",
        "email",
        "phone",
        "profileImage",
        "role",
        "status",
        "lastLogin",
        "createdAt",
        "updatedAt"
})
public class UserResponse {
    private String id;
    private String fullName;
    private String email;
    private String phone;
    private String profileImage;
    private UserRole role;
    private UserStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime lastLogin;

}
