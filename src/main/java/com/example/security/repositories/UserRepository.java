package com.example.security.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.security.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
