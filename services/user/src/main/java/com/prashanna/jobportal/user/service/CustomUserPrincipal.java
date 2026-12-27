package com.prashanna.jobportal.user.service;

import java.util.Collection;
import java.util.List;

import com.prashanna.commonLib.domain.UserStatus;
import com.prashanna.jobportal.user.modal.User;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public record CustomUserPrincipal(
        String id, String email, String password, String role, boolean enabled) implements UserDetails {

    public static CustomUserPrincipal from(User user) {
        return new CustomUserPrincipal(user.getId(), user.getEmail(), user.getPassword(),
                user.getRole().name(), user.getStatus() == UserStatus.ACTIVE);
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(role));
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }

}
