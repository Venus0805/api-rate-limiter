package com.venus.rate_limiter.service;

import org.springframework.stereotype.Service;

import com.venus.rate_limiter.config.RateLimiterInterceptor;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class RateLimiterService {

    private final Map<String, List<Long>> requestLog = new ConcurrentHashMap<>();

    private static final int MAX_REQUESTS = 5;
    private static final long WINDOW_SIZE = 10 * 1000; // 10 seconds

    public boolean allowRequest(String clientId) {
        long now = System.currentTimeMillis();

        requestLog.putIfAbsent(clientId, new ArrayList<>());
        List<Long> timestamps = requestLog.get(clientId);

        synchronized (timestamps) {

            // Remove old timestamps
            timestamps.removeIf(time -> now - time > WINDOW_SIZE);

            if (timestamps.size() < MAX_REQUESTS) {
                timestamps.add(now);
                return true;
            }

            return false;
        }
    }
}