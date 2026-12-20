package LLD.Problems.MovieBookingSystem.models;

public class User {
  private int userId;
  private String name;
  private String emailAddress;

  public User(int userId, String name, String emailAddress) {
    this.userId = userId;
    this.name = name;
    this.emailAddress = emailAddress;
  }

  public int getUserId() {
    return userId;
  }

  public String getName() {
    return name;
  }

  public String getEmailAddress() {
    return emailAddress;
  }
}
