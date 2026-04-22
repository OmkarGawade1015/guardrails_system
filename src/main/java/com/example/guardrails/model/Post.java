package com.example.guardrails.model;

import java.time.LocalDateTime;

import jakarta.persistence.Id;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import lombok.Data;

@Entity
@Data
public class Post {
    @Id @GeneratedValue
    private Long id;

    private Long authorId;
    private String content;
    private LocalDateTime createdAt;
}