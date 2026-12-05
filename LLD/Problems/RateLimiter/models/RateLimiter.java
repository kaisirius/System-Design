package LLD.Problems.RateLimiter.models;

import LLD.Problems.RateLimiter.strategy.RateLimitStrategy;

public class RateLimiter {
  private final RateLimitStrategy strategy;
  private final RateLimitConfig config;

  public RateLimiter(RateLimitStrategy strategy, RateLimitConfig config) {
    this.strategy = strategy;
    this.config = config;
  }

  public boolean checkRequestLimit() {
    return strategy.checkRequest(config);
  }
}
