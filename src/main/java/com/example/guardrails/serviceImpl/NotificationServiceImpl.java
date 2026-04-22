package com.example.guardrails.serviceImpl;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.guardrails.service.NotificationService;
import com.example.guardrails.service.RedisService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    @Autowired
	private RedisService redisService;

    @Override
    public void handleNotification(Long userId, String message) {

        String cooldownKey = "notif:user:" + userId;

        if (redisService.hasKey(cooldownKey)) {

            redisService.pushToList(
                "user:" + userId + ":pending",
                message
            );

        } else {
            System.out.println("Push Notification Sent");

            redisService.setWithTTL(
                cooldownKey,
                "1",
                Duration.ofMinutes(15)
            );
        }
    }
}