package com.example.guardrails.service;

import java.time.Duration;

public interface RedisService {

    Long increment(String key);

    Long incrementBy(String key, int value);

    boolean hasKey(String key);

    void setWithTTL(String key, String value, Duration ttl);

    void pushToList(String key, String value);

    Long getListSize(String key);

    void deleteKey(String key);
}
