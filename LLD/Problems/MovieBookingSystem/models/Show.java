package LLD.Problems.MovieBookingSystem.models;

import java.util.Date;

public class Show {
  private int showId;
  private Movie movie;
  private Theatre theatre;
  private Screen screen;
  private Date startTime; 

  public Show(int showId, Movie movie, Theatre theatre, Screen screen, Date startTime) {
    this.showId = showId;
    this.movie = movie;
    this.theatre = theatre;
    this.screen = screen;
    this.startTime = startTime;
  }

  public int getShowId() {
    return showId;
  }

  public Movie getMovie() {
    return movie;
  }

  public Theatre getTheatre() {
    return theatre;
  }

  public Screen getScreen() {
    return screen;
  }

  public Date getStartTime() {
    return startTime;
  }

  public int getDurationInMinutes() {
    return movie.getDurationInMinutes();
  }
}
