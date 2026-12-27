package com.prashanna.jobportal.user.payload;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class UpdateUserRequest {
    private String fullName;
    private String profileURL;
    private String phone;
}
