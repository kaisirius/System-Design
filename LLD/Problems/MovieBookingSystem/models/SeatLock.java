package LLD.Problems.MovieBookingSystem.models;

import java.time.Instant;
import java.util.Date;

public class SeatLock {
  private Seat seat;
  private Show show;
  private User lockedBy;
  private Integer timeoutInSeconds;
  private Date lastLockTime;

  public SeatLock(Seat seat, Show show, User lockedBy, Integer timeoutInSeconds, Date lastLockTime) {
    this.seat = seat;
    this.show = show;
    this.lockedBy = lockedBy;
    this.timeoutInSeconds = timeoutInSeconds;
    this.lastLockTime = lastLockTime;
  }

  public boolean isLockExpired() {
    Instant currentLockInstant = (new Date()).toInstant();
    Instant lastLockValidInstant = lastLockTime.toInstant().plusSeconds(timeoutInSeconds);

    return lastLockValidInstant.isBefore(currentLockInstant);
  }

  public Seat getSeat() {
    return seat;
  }

  public Show getShow() {
    return show;
  }

  public User getLockedBy() {
    return lockedBy;
  }

  public Integer getTimeoutInSeconds() {
    return timeoutInSeconds;
  }

  public Date getLastLockTime() {
    return lastLockTime;
  }

  public void setSeat(Seat seat) {
    this.seat = seat;
  }

  public void setShow(Show show) {
    this.show = show;
  }

  public void setLockedBy(User lockedBy) {
    this.lockedBy = lockedBy;
  }

  public void setTimeoutInSeconds(Integer timeoutInSeconds) {
      this.timeoutInSeconds = timeoutInSeconds;
  }

  public void setLastLockTime(Date lastLockTime) {
    this.lastLockTime = lastLockTime;
  }
}
