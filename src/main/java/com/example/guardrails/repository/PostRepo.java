package com.example.guardrails.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.guardrails.model.Post;

@Repository
public interface PostRepo extends JpaRepository<Post, Long> {
}