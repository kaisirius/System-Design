package LLD.Problems.MovieBookingSystem.services;

import java.util.ArrayList;
import java.util.List;

import LLD.Problems.MovieBookingSystem.SeatLockProvider.ISeatLockProvider;
import LLD.Problems.MovieBookingSystem.models.Seat;
import LLD.Problems.MovieBookingSystem.models.Show;
import LLD.Problems.MovieBookingSystem.models.User;

public class SeatAvailabilityService {
  private BookingService bookingService;
  private ISeatLockProvider seatLockProvider;

  public SeatAvailabilityService(BookingService bookingService, ISeatLockProvider seatLockProvider) {
    this.bookingService = bookingService;
    this.seatLockProvider = seatLockProvider;
  }

  public List<Seat> getAvailableSeats(Show show) {
    List<Seat> allSeats = show.getScreen().getSeats();

    List<Seat> unavailableSeats = getUnAvailableSeats(show);

    // Start with all seats, and remove unavailable ones
    List<Seat> availableSeats = new ArrayList<>(allSeats);
    availableSeats.removeAll(unavailableSeats);
    return availableSeats;
  }

  public List<Seat> getUnAvailableSeats(Show show) {
    List<Seat> unavailableSeats = bookingService.getBookedSeats(show);
    unavailableSeats.addAll(seatLockProvider.getLockedSeats(show));

    return unavailableSeats;
  }
}
