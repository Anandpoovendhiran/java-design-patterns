package org.mine.lld.ratelimiter;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ConcurrentHashMap;

public class LeakyBucketRateLimiter implements RateLimitter{

    int capacity;
    int leakyRate;

    public LeakyBucketRateLimiter(int capacity, int leakyRate) {
        this.capacity = capacity;
        this.leakyRate = leakyRate;
    }
    private final ConcurrentHashMap<String, Bucket> buckets = new ConcurrentHashMap<>();

    @Override
    public boolean allowedRequest(String userId) {
        Bucket bucket = buckets.computeIfAbsent(userId, k -> new Bucket(capacity, leakyRate));
        return bucket.consume();
    }

    public static class Bucket {
        private Deque queue;
        private long lastLeakTimeMillis;
        private final int capacity;
        private final int leakyRate;

        Bucket(int capacity, int leakyRate) {
            this.capacity = capacity;
            this.leakyRate = leakyRate;
            this.queue = new ArrayDeque();
            this.lastLeakTimeMillis = System.currentTimeMillis();
        }

        synchronized boolean consume() {
            leak();
            if (queue.size() < capacity) {
                 queue.add(System.currentTimeMillis());
                return true;
            }
            return false;
        }

        private void leak() {
            long now = System.currentTimeMillis();
            long elapsedMillis = now - lastLeakTimeMillis;

            double requestToLeak = (elapsedMillis / 1000.0) * leakyRate;

            for(int i=0;i<requestToLeak && !queue.isEmpty();i++) {
                queue.poll();
            }
            if (requestToLeak > 0) {
                lastLeakTimeMillis = now;
            }
        }
    }
}
