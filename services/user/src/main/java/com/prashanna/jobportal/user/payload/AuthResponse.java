package com.prashanna.jobportal.user.payload;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.prashanna.commonLib.dto.response.UserResponse;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonPropertyOrder({
        "title",
        "message",
        "accessToken",
        "refreshToken"
})
public class AuthResponse {
    private String accessToken;
    private String refreshToken;
    private String title;
    private String message;

}
