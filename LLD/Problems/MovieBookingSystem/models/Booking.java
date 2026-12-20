package LLD.Problems.MovieBookingSystem.models;

import java.util.List;

import LLD.Problems.MovieBookingSystem.enums.BookingStatus;

public class Booking {
  private int bookingId;
  private Show show;
  private BookingStatus bookingStatus;
  private User bookedBy;
  private List<Seat> seats;
  private double amount;

  public Booking(int bookingId, Show show, User bookedBy, List<Seat> seats, double amount) {
    this.bookingId = bookingId;
    this.show = show;
    this.bookingStatus = BookingStatus.CREATED;
    this.bookedBy = bookedBy;
    this.seats = seats;
    this.amount = amount;
  }

  public int getBookingId() {
    return bookingId;
  }

  public Show getShow() {
    return show;
  }

  public BookingStatus getBookingStatus() {
    return bookingStatus;
  }

  public User getBookedBy() {
    return bookedBy;
  }

  public List<Seat> getBookedSeats() {
    return seats;
  }

  public double getAmount() {
    return amount;
  }

  public void expireBooking() {
    bookingStatus = BookingStatus.EXPIRED;
  } 

  public void confirmBooking() {
    bookingStatus = BookingStatus.CONFIRMED;
  }

  public boolean isConfirmed() {
    return (bookingStatus == BookingStatus.CONFIRMED);
  }
}
