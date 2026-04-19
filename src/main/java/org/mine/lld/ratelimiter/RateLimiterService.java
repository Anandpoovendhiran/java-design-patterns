package org.mine.lld.ratelimiter;

public class RateLimiterService {
    RateLimitter rateLimitter;

    RateLimiterService(RateLimitterType rateLimitterType, Integer capacity, Integer refillRateOrSeconds){
          this.rateLimitter = RateLimitterFactory.create(rateLimitterType,capacity, refillRateOrSeconds);
    }

    public boolean allowedRequest(String userId) {
        return rateLimitter.allowedRequest(userId);
    }
}
