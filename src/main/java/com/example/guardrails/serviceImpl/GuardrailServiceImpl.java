package com.example.guardrails.serviceImpl;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.guardrails.service.GuardrailService;
import com.example.guardrails.service.RedisService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GuardrailServiceImpl implements GuardrailService {
	
	
    @Autowired
    private RedisService redisService;

    @Override
    public void checkBotLimit(Long postId) {

        String key = "post:" + postId + ":bot_count";

        Long count = redisService.increment(key);

        if (count > 100) {
            throw new RuntimeException("Too many bot requests");
        }
    }

    @Override
    public void checkDepth(int depth) {
        if (depth > 20) {
            throw new RuntimeException("Depth limit exceeded");
        }
    }

    @Override
    public void checkCooldown(Long botId, Long userId) {

        String key = "cooldown:bot_" + botId + ":human_" + userId;

        if (redisService.hasKey(key)) {
            throw new RuntimeException("Cooldown active");
        }

        redisService.setWithTTL(key, "1", Duration.ofMinutes(10));
    }
}