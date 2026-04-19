package org.mine.lld.ratelimiter;

public interface RateLimitter {
    boolean allowedRequest(String userId);
}
