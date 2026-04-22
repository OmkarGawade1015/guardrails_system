package com.example.guardrails.service;

public interface GuardrailService {

    void checkBotLimit(Long postId);

    void checkDepth(int depth);

    void checkCooldown(Long botId, Long userId);
}