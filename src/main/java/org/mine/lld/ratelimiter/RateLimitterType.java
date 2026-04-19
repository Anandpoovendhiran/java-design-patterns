package org.mine.lld.ratelimiter;

public enum RateLimitterType {
    TOKEN_BUCKET,
    LEAKEY_BUCKET,
    FIXER_WINDOW,
    SLIDING_WINDOW,
    SLIDING_WINDOW_COUNTER
}
