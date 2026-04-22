package com.example.guardrails.dto;

import lombok.Data;

@Data
public class PostRequest {
    private Long authorId;
    private String content;
}