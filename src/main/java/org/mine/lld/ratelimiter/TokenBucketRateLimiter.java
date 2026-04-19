package org.mine.lld.ratelimiter;

import java.util.concurrent.ConcurrentHashMap;

public class TokenBucketRateLimiter implements RateLimitter {

    private final int capacity;
    private final int refillRate; // tokens per second

    private final ConcurrentHashMap<String, Bucket> buckets = new ConcurrentHashMap<>();

    public TokenBucketRateLimiter(int capacity, int refillRate) {
        this.capacity = capacity;
        this.refillRate = refillRate;
    }

    @Override
    public boolean allowedRequest(String userId) {
        Bucket bucket = buckets.computeIfAbsent(userId,
                k -> new Bucket(capacity, refillRate));

        return bucket.consume();
    }

    public static class Bucket {
        private double tokens;
        private long lastRefillTimeMillis;
        private final int capacity;
        private final int refillRate;

        Bucket(int capacity, int refillRate) {
            this.capacity = capacity;
            this.refillRate = refillRate;
            this.tokens = capacity;
            this.lastRefillTimeMillis = System.currentTimeMillis();
        }

        synchronized boolean consume() {
            refill();
            if (tokens >= 1) {
                tokens -= 1;
                return true;
            }
            return false;
        }

        private void refill() {
            long now = System.currentTimeMillis();
            long elapsedMillis = now - lastRefillTimeMillis;

            double tokensToAdd = (elapsedMillis / 1000.0) * refillRate;

            if (tokensToAdd > 0) {
                tokens = Math.min(capacity, tokens + tokensToAdd);
                lastRefillTimeMillis = now;
            }
        }
    }
}