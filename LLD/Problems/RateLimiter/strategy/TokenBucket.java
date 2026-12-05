package LLD.Problems.RateLimiter.strategy;

import java.time.LocalDateTime;

import LLD.Problems.RateLimiter.models.RateLimitConfig;

public class TokenBucket implements RateLimitStrategy {
  private int tokens;
  private long lastRefill;

  public TokenBucket(RateLimitConfig config) {
    tokens = config.getMaxAllowedReqs();
    lastRefill = System.currentTimeMillis();
  }

  @Override
  public boolean checkRequest(RateLimitConfig config) {
    boolean isAllowed = false;
    long now = System.currentTimeMillis();
    
    synchronized(this) {
      refillToken(now, config);

      if(tokens > 0) {
        isAllowed = true;
        --tokens;
      } 
    }
  
    return isAllowed;
  }

  private void refillToken(long currentTime, RateLimitConfig config) {
    long timeGap = currentTime - lastRefill;
    int refillRate = config.getWindowInSeconds() / config.getMaxAllowedReqs();
    
    tokens += (timeGap / refillRate);
    lastRefill = currentTime;
  }
}
