package LLD.Problems.MovieBookingSystem.models;

import java.util.ArrayList;
import java.util.List;

public class Screen {
  private int screenId;
  private String screenName;
  private Theatre theatre;
  private List<Seat> seats;

  public Screen(int screenId, String screenName, Theatre theatre) {
    this.screenId = screenId;
    this.screenName = screenName;
    this.theatre = theatre;
    seats = new ArrayList<>();
  }

  public void addSeat(Seat seat) {
    seats.add(seat);
  }

  public int getId() {
    return screenId;
  }

  public String getScreenName() {
    return screenName;
  }

  public Theatre getTheatre() {
    return theatre;
  }

  public List<Seat> getSeats() {
    return seats;
  }
}
