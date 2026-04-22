package com.example.guardrails.serviceImpl;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import com.example.guardrails.service.RedisService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RedisServiceImpl implements RedisService {
	
	
    @Autowired
    private StringRedisTemplate redisTemplate;

    @Override
    public Long increment(String key) {
        return redisTemplate.opsForValue().increment(key);
    }

    @Override
    public Long incrementBy(String key, int value) {
        return redisTemplate.opsForValue().increment(key, value);
    }

    @Override
    public boolean hasKey(String key) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(key));
    }

    @Override
    public void setWithTTL(String key, String value, Duration ttl) {
        redisTemplate.opsForValue().set(key, value, ttl);
    }

    @Override
    public void pushToList(String key, String value) {
        redisTemplate.opsForList().rightPush(key, value);
    }

    @Override
    public Long getListSize(String key) {
        return redisTemplate.opsForList().size(key);
    }

    @Override
    public void deleteKey(String key) {
        redisTemplate.delete(key);
    }

//	@Override
//	public void setWithTTL(String key, String value, Duration ttl) {
//		// TODO Auto-generated method stub
//		
//	}
}
