package LLD.Problems.MovieBookingSystem.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

import LLD.Problems.MovieBookingSystem.SeatLockProvider.ISeatLockProvider;
import LLD.Problems.MovieBookingSystem.enums.BookingStatus;
import LLD.Problems.MovieBookingSystem.models.Booking;
import LLD.Problems.MovieBookingSystem.models.Seat;
import LLD.Problems.MovieBookingSystem.models.Show;
import LLD.Problems.MovieBookingSystem.models.User;

public class BookingService {
  private Map<Integer, Booking> bookings;
  private AtomicInteger bookingCounter;
  private ISeatLockProvider seatLockProvider;

  public BookingService(ISeatLockProvider seatLockProvider) {
    bookings = new ConcurrentHashMap<>();
    bookingCounter = new AtomicInteger(1);
    this.seatLockProvider = seatLockProvider;
  }

  public Booking getBookingById(int id) {
    return bookings.get(id);
  }

  public List<Booking> getAllBookings(final Show show) {
    List<Booking> response = new ArrayList<>();
    for (Booking booking : bookings.values()) {
        if (booking.getShow().equals(show)) response.add(booking);
    }
    return response;
  }

  public Booking createBooking(Show show, List<Seat> seats, User user, double amount) throws Exception {
    if(isAnySeatAlreadyBooked(show, seats)) throw new Exception("Seat already booked");

    seatLockProvider.lockSeats(show, seats, user);
    int bookingId = bookingCounter.getAndIncrement();
    Booking booking = new Booking(bookingId, show, user, seats, amount);
    bookings.put(bookingId, booking);
    
    return booking;
  }

  public List<Seat> getBookedSeats(Show show) {
    List<Seat> response = new ArrayList<>();
    for (Booking booking : bookings.values()) {
        if (booking.getShow().equals(show) && booking.getBookingStatus() == BookingStatus.CONFIRMED) response.addAll(booking.getBookedSeats());
    }
    return response;
  }

  public boolean isAnySeatAlreadyBooked(Show show, List<Seat> seats) {
    List<Seat> bookedSeats = getBookedSeats(show);
    for(Seat seat: seats) {
      if(bookedSeats.contains(seat)) return true;
    }
    return false;
  }

  public void confirmBooking(int bookingId, User user) throws Exception {
    Booking booking = bookings.get(bookingId);

    if(!booking.getBookedBy().equals(user)) throw new Exception("Can't confirm other person booking");

    for(Seat seat: booking.getBookedSeats()) {
      if(!seatLockProvider.validateLock(booking.getShow(), seat, user)) throw new Exception("Acquired Lock is either invalid or has Expired");
    }
    booking.confirmBooking();
  }
  
}
