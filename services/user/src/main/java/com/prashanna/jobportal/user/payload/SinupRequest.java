package com.prashanna.jobportal.user.payload;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import lombok.Data;

@Data
public class SinupRequest {

    @NotBlank(message = "fullName is required")
    private String fullName;

    @NotBlank(message = "email is required")
    @Email(message = "email must be valid")
    @NotNull(message = "email can't be null")
    private String email;

    @NotBlank(message = "password is required")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&#^()_+\\-=])[A-Za-z\\d@$!%*?&#^()_+\\-=]{14,}$", message = "Password must be at least 14 characters and contain uppercase, lowercase, number, and special character.")
    private String password;

    @NotBlank(message = "phone is required")
    private String phone;
    @NotNull(message = "role is required")
    private ClientRole role;

}
