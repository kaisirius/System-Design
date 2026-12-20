package LLD.Problems.MovieBookingSystem.controllers;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import LLD.Problems.MovieBookingSystem.models.Movie;
import LLD.Problems.MovieBookingSystem.models.Screen;
import LLD.Problems.MovieBookingSystem.models.Seat;
import LLD.Problems.MovieBookingSystem.models.Show;
import LLD.Problems.MovieBookingSystem.services.MovieService;
import LLD.Problems.MovieBookingSystem.services.SeatAvailabilityService;
import LLD.Problems.MovieBookingSystem.services.ShowService;
import LLD.Problems.MovieBookingSystem.services.TheatreService;

public class ShowController {
  private final SeatAvailabilityService seatAvailabilityService;
  private final ShowService showService;
  private final TheatreService theatreService;
  private final MovieService movieService;

  // Constructor to inject all required services
  public ShowController(SeatAvailabilityService seatAvailabilityService, ShowService showService,
                        TheatreService theatreService, MovieService movieService) {
      this.seatAvailabilityService = seatAvailabilityService;
      this.showService = showService;
      this.theatreService = theatreService;
      this.movieService = movieService;
  }

  public int createShow(final int movieId, final int screenId, final Date startTime,
                            final Integer durationInSeconds) throws Exception{
      final Screen screen = theatreService.getScreen(screenId);
      final Movie movie = movieService.getMovie(movieId);
      return showService.createShow(movie, screen, startTime, durationInSeconds).getShowId();

  }

  public List<Integer> getAvailableSeats(final int showId) throws Exception{
      final Show show = showService.getShow(showId);
      final List<Seat> availableSeats = seatAvailabilityService.getAvailableSeats(show);
      return availableSeats.stream().map(Seat::getId).collect(Collectors.toList());
  }
}
