package com.prashanna.jobportal.user.repository;

import java.util.Optional;

import com.prashanna.jobportal.user.modal.User;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, String> {

    Optional<User> findByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCase(String email);

}
