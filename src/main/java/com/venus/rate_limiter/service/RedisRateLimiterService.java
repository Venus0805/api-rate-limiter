package com.venus.rate_limiter.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class RedisRateLimiterService {

    @Autowired
    private StringRedisTemplate redisTemplate;

    @Value("${rate.limit}")
    private int maxRequests;

    @Value("${rate.window}")
    private int windowSize;

    public boolean allowRequest(String clientId) {

        String key = "rate_limit:" + clientId;

        Long count = redisTemplate.opsForValue().increment(key);

        if (count == 1) {
            redisTemplate.expire(key, windowSize, TimeUnit.SECONDS);
        }

        return count <= maxRequests;
    }
}