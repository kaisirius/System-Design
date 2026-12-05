package LLD.Problems.RateLimiter.factory;

import LLD.Problems.RateLimiter.enums.RateLimitType;
import LLD.Problems.RateLimiter.enums.UserTier;
import LLD.Problems.RateLimiter.models.RateLimitConfig;
import LLD.Problems.RateLimiter.models.RateLimiter;
import LLD.Problems.RateLimiter.strategy.FixedWindow;
import LLD.Problems.RateLimiter.strategy.SlidingWindow;
import LLD.Problems.RateLimiter.strategy.TokenBucket;

public class RateLimiterFactory {
  public static RateLimiter createRateLimiter(UserTier tier, RateLimitConfig config, RateLimitType type) {
    if(tier == UserTier.FREE) {
      if(type == RateLimitType.TOKEN_BUCKET) {
        return new RateLimiter(new TokenBucket(config), config);
      } else if(type == RateLimitType.FIXED_WINDOW) {
        return new RateLimiter(new FixedWindow(config), config);
      } else {
        throw new IllegalArgumentException();
      }
    } else if(UserTier.PREMIUM == tier) {
      if(type == RateLimitType.SLIDING_WINDOW) {
        return new RateLimiter(new SlidingWindow(config), config);
      } else {
        throw new IllegalArgumentException();
      }
    } else {
      throw new IllegalArgumentException();
    }
  }
}
