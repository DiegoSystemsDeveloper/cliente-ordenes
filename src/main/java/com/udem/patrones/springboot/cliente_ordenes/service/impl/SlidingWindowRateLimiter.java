package com.udem.patrones.springboot.cliente_ordenes.service.impl;

import com.udem.patrones.springboot.cliente_ordenes.service.RateLimiter;
import org.springframework.stereotype.Service;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class SlidingWindowRateLimiter implements RateLimiter {
    private final Map<String, Deque<Long>> buckets = new ConcurrentHashMap<>();
    private final int limit = 5;
    private final long windowMs = 60000;

    @Override public boolean allow(String key) {
        long now = System.currentTimeMillis();
        Deque<Long> q = buckets.computeIfAbsent(key, k -> new ArrayDeque<>());
        while(!q.isEmpty() && (now - q.peekFirst()) > windowMs) q.pollFirst();
        if (q.size() >= limit) return false;
        q.addLast(now);
        return true;
    }
}
