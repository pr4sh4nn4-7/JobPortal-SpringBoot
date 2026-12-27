package com.prashanna.jobportal.user.service.mapper;

import java.util.List;

import com.prashanna.commonLib.domain.UserRole;
import com.prashanna.commonLib.dto.response.UserIdResponse;
import com.prashanna.commonLib.dto.response.UserResponse;
import com.prashanna.jobportal.user.modal.User;
import com.prashanna.jobportal.user.payload.ClientRole;

public class UserMap {
    public static UserResponse userMapToUserResponse(User user) {
        UserResponse res = new UserResponse();
        res.setEmail(user.getEmail());

        res.setFullName(user.getFullname());
        res.setRole(user.getRole());
        res.setStatus(user.getStatus());
        res.setCreatedAt(user.getCreatedAt());
        res.setId(user.getId());
        res.setLastLogin(user.getLastLong());
        res.setPhone(user.getPhone());
        res.setProfileImage(user.getProfileImage());
        res.setUpdatedAt(user.getUpdatedAt());
        return res;

    }

    public static UserIdResponse mapToUserIdResponse(User user) {
        return UserIdResponse.builder()
                .fullName(user.getFullname())
                .URL(user.getProfileImage())
                .build();
    }

    public static UserRole mapToUserRole(ClientRole req) {
        List<String> allowed = List.of("ROLE_JOB_SEEKER", "ROLE_EMPLOYER");
        if (!allowed.contains(req.name())) {
            throw new IllegalArgumentException("role must be either ROLE_JOB_SEEKER or ROLE_EMPLOYER");
        }
        if (req.name() == "ROLE_JOB_SEEKER")
            return UserRole.ROLE_JOB_SEEKER;
        return UserRole.ROLE_EMPLOYER;

    }

}
