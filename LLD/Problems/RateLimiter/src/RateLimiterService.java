import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import LLD.Problems.RateLimiter.enums.RateLimitType;
import LLD.Problems.RateLimiter.enums.UserTier;
import LLD.Problems.RateLimiter.factory.RateLimiterFactory;
import LLD.Problems.RateLimiter.models.RateLimitConfig;
import LLD.Problems.RateLimiter.models.RateLimiter;
import LLD.Problems.RateLimiter.models.User;

public class RateLimiterService {
  private Map<String, RateLimiter> rateLimiters;

  public RateLimiterService() {
    rateLimiters = new ConcurrentHashMap<>();
  }

  public boolean handleRequest(String userId) {
    if(rateLimiters.containsKey(userId)) {
      return rateLimiters.get(userId).checkRequestLimit();
    } else {
      throw new IllegalArgumentException();
    }
  }

  public void addUser(User user, RateLimitConfig config, RateLimitType type) {
      rateLimiters.put(user.getUserId(), RateLimiterFactory.createRateLimiter(user.getUserTier(), config, type));    
  }
}
