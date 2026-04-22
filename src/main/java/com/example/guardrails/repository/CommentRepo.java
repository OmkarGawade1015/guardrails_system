package com.example.guardrails.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.guardrails.model.Comment;

@Repository
public interface CommentRepo extends JpaRepository<Comment, Long> {
}
