package com.prashanna.jobportal.user.config;

import com.prashanna.jobportal.user.repository.UserRepo;
import com.prashanna.jobportal.user.service.CustomUserPrincipal;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetails implements UserDetailsService {
    private final UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return userRepo.findByEmailIgnoreCase(email)
                .map(CustomUserPrincipal::from)
                .orElseThrow(() -> new BadCredentialsException("Invalid user or password"));

    }

}
