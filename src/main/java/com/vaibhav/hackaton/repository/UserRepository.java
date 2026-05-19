package com.vaibhav.hackaton.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vaibhav.hackaton.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);
    // Login and lookup by email

    boolean existsByEmail(String email);
    // Block duplicate registrations

    List<User> findByRole(String role);
    // Get all judges or all organizers
}
