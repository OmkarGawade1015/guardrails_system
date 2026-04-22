package com.example.guardrails.dto;

import lombok.Data;

@Data
public class CommentRequest {

    private Long authorId;
    private String content;
    private int depthLevel;

    private boolean isBot;
    private Long targetUserId; // notification + cooldown
}
