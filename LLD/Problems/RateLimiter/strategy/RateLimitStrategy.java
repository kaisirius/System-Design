package LLD.Problems.RateLimiter.strategy;

import LLD.Problems.RateLimiter.models.RateLimitConfig;

public interface RateLimitStrategy {
  public boolean checkRequest(RateLimitConfig config);
}
