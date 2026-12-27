package com.prashanna.jobportal.user.config;

import com.prashanna.commonLib.domain.UserRole;
import com.prashanna.commonLib.domain.UserStatus;
import com.prashanna.jobportal.user.modal.User;
import com.prashanna.jobportal.user.repository.UserRepo;
import com.prashanna.jobportal.user.utils.InputNormalization;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
@ConditionalOnProperty(name = "app.admin.seed", havingValue = "true")
public class AdminSeeder implements ApplicationRunner {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.email}")
    private String email;

    @Value("${app.admin.password}")
    private String password;

    @Override
    public void run(ApplicationArguments args) {
        if (email.isBlank() || password.length() < 14) {
            throw new IllegalStateException("Admin email is required and password needs 14+ characters");
        }

        String normalized = InputNormalization.nomalizeEmail(email);

        // never overwrite or promote an existing account
        if (userRepo.existsByEmailIgnoreCase(normalized)) {
            log.info("Account for admin email already exists, skipping seed");
            return;
        }

        User admin = new User();
        admin.setFullname("system admin");
        admin.setEmail(normalized);
        admin.setPassword(passwordEncoder.encode(password));
        admin.setRole(UserRole.ROLE_ADMIN);
        admin.setStatus(UserStatus.ACTIVE);
        userRepo.save(admin);

        log.info("Admin account created");
    }
}
