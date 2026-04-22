package com.example.guardrails.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.guardrails.model.User;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {
}