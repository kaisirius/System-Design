package LLD.Problems.MovieBookingSystem.controllers;

import java.util.ArrayList;
import java.util.List;

import LLD.Problems.MovieBookingSystem.models.Seat;
import LLD.Problems.MovieBookingSystem.models.Show;
import LLD.Problems.MovieBookingSystem.models.User;
import LLD.Problems.MovieBookingSystem.services.BookingService;
import LLD.Problems.MovieBookingSystem.services.ShowService;
import LLD.Problems.MovieBookingSystem.services.TheatreService;

public class BookingController {
  private final ShowService showService;
  private final BookingService bookingService;
  private final TheatreService theatreService;

  public BookingController(final ShowService showService, final BookingService bookingService,
                            final TheatreService theatreService){
      this.showService = showService;
      this.bookingService = bookingService;
      this.theatreService = theatreService;
  }

  public int createBooking(final User user, final int showId, final List<Integer> seatsIds) throws Exception{
      final Show show = showService.getShow(showId); // Retrieve the show object
      // Convert seat IDs to Seat objects
      final List<Seat> seats = new ArrayList<>();
      for (Integer seatsId : seatsIds) {
          Seat seat = theatreService.getSeat(seatsId);
          seats.add(seat);
      }
      return bookingService.createBooking(show, seats, user, 100.0).getBookingId(); // Create and return booking ID
  }
}
