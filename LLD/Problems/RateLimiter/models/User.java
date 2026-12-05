package LLD.Problems.RateLimiter.models;

import java.util.UUID;

import LLD.Problems.RateLimiter.enums.UserTier;

public class User {
  private String userId;
  private UserTier userTier;

  public User(UserTier tier) {
    userId = UUID.randomUUID().toString();
    userTier = tier;
  }

  public String getUserId() {
    return userId;
  }

  public UserTier getUserTier() {
    return userTier;
  }
}
