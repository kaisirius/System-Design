package LLD.Problems.MovieBookingSystem.models;

import LLD.Problems.MovieBookingSystem.enums.SeatCategory;

public class Seat {
  private int seatId;
  private int row;
  private SeatCategory seatCategory;

  public Seat(int seatId, int row, SeatCategory seatCategory) {
    this.seatId = seatId;
    this.row = row;
    this.seatCategory = seatCategory;
  }

  public int getId() {
    return seatId;
  }

  public int getRow() {
    return row;
  }

  public SeatCategory getSeatCategory() {
    return seatCategory;
  }
}
