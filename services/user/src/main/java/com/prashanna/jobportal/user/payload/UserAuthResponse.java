package com.prashanna.jobportal.user.payload;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
public record UserAuthResponse(String accessToken,
        String title,
        String message) {

}
