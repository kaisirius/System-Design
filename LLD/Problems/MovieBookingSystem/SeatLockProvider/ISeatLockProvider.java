package LLD.Problems.MovieBookingSystem.SeatLockProvider;

import java.util.List;

import LLD.Problems.MovieBookingSystem.models.Seat;
import LLD.Problems.MovieBookingSystem.models.Show;
import LLD.Problems.MovieBookingSystem.models.User;

public interface ISeatLockProvider {
  public void lockSeats(Show show, List<Seat> seats, User user) throws Exception;
  public void unlockSeats(Show show, List<Seat> seats, User user);
  public boolean validateLock(Show show, Seat seat, User user);
  public List<Seat> getLockedSeats(Show show);
}
