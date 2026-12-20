package LLD.Problems.MovieBookingSystem.models;

import java.util.ArrayList;
import java.util.List;

public class Theatre {
  private int theatreId;
  private String theatreName;
  private List<Screen> screens;

  public Theatre(int theatreId, String name) {
    this.theatreId = theatreId;
    this.theatreName = name;
    screens = new ArrayList<>();
  }

  public void addScreen(Screen screen) {
    screens.add(screen);
  }

  public int getId() {
    return theatreId;
  }

  public String getTheatreName() {
    return theatreName;
  }
}

