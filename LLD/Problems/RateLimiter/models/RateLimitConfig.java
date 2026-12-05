package LLD.Problems.RateLimiter.models;

public class RateLimitConfig {
  private final int windowInSeconds;
  private final int maxAllowedReqs;

  public RateLimitConfig(int window, int maxReqs) {
    windowInSeconds = window;
    maxAllowedReqs = maxReqs;
  }

  public int getWindowInSeconds() {
    return windowInSeconds;
  }

  public int getMaxAllowedReqs() {
    return maxAllowedReqs;
  }
}
