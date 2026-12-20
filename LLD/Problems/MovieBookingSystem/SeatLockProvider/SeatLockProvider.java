package LLD.Problems.MovieBookingSystem.SeatLockProvider;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import LLD.Problems.MovieBookingSystem.models.Seat;
import LLD.Problems.MovieBookingSystem.models.SeatLock;
import LLD.Problems.MovieBookingSystem.models.Show;
import LLD.Problems.MovieBookingSystem.models.User;

public class SeatLockProvider implements ISeatLockProvider {
  private Integer lockTimeoutInSeconds;
  private Map<Show, Map<Seat, SeatLock>> locks;

  public SeatLockProvider(Integer lockTimeoutInSeconds) {
    locks = new ConcurrentHashMap<>();
    this.lockTimeoutInSeconds = lockTimeoutInSeconds;
  }
  @Override
  public void lockSeats(Show show, List<Seat> seats, User user) throws Exception {
    Map<Seat, SeatLock> seatLocks = locks.computeIfAbsent(show, s -> new ConcurrentHashMap<Seat, SeatLock>());

    synchronized(seatLocks) {
      for(Seat seat: seats) {
        if(seatLocks.containsKey(seat)) {
          if(!seatLocks.get(seat).isLockExpired()) {
            throw new Exception("Lock has not expired");
          }
        }
      }

      // all locks either available or expired
      Date date = new Date();
      for(Seat seat: seats) {
        SeatLock seatLock = new SeatLock(seat, show, user, lockTimeoutInSeconds, date);
        seatLocks.put(seat, seatLock);
      }
    }

  }

  @Override
  public void unlockSeats(Show show, List<Seat> seats, User user) {
    Map<Seat, SeatLock> seatLocks = locks.get(show);
    if(seatLocks == null) return;

    synchronized(seatLocks) {
      for(Seat seat: seats) {
        if(seatLocks.containsKey(seat) && seatLocks.get(seat).getLockedBy() == user) {
          seatLocks.remove(seat);
        }    
        
      }
    }
  }

  @Override
  public boolean validateLock(Show show, Seat seat, User user) {
    Map<Seat, SeatLock> seatLocks = locks.get(show);
    if(seatLocks == null) return false;

    synchronized(seatLocks) {
      SeatLock seatLock = seatLocks.get(seat);
      System.out.println(seatLock.isLockExpired());
      if(seatLock != null && !seatLock.isLockExpired() && seatLock.getLockedBy().equals(user)) return true;
      return false;
    }
  }

  @Override
  public List<Seat> getLockedSeats(Show show) {
    Map<Seat, SeatLock> seatLocks = locks.get(show);
    List<Seat> lockedSeats = new ArrayList<>();
    if(seatLocks == null) return lockedSeats;

    synchronized(seatLocks) {
      for(Map.Entry<Seat, SeatLock> lock: seatLocks.entrySet()) {
        if(!lock.getValue().isLockExpired()) {
          lockedSeats.add(lock.getKey());
        }
      }
      return lockedSeats;
    }
  }
}
