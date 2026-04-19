package org.mine.lld.ratelimiter;

public final class RateLimitterFactory {

    private RateLimitterFactory(){}

    public static RateLimitter create(RateLimitterType type, Integer capacity, Integer refillOrSeconds) {
        if (type == null) {
            throw new IllegalArgumentException("RateLimitterType cannot be null");
        }

        switch (type) {
            case TOKEN_BUCKET:
                return new TokenBucketRateLimiter(capacity,refillOrSeconds);

            case LEAKEY_BUCKET:
                return new LeakyBucketRateLimiter(capacity, refillOrSeconds);

            case FIXER_WINDOW:
               // return new FixedWindowRateLimiter();

            case SLIDING_WINDOW:
               // return new SlidingWindowRateLimiter();

            case SLIDING_WINDOW_COUNTER:
               // return new SlidingWindowCounterRateLimiter();

            default:
                throw new UnsupportedOperationException("Unsupported RateLimitterType: " + type);
        }
    }
}