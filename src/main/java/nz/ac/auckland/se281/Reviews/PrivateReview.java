package nz.ac.auckland.se281.Reviews;

public class PrivateReview extends Review {

  private boolean followUp;
  private boolean resolved;
  private String followUpMessage;
  private String email;

  public PrivateReview(
      String name,
      int rating,
      String comment,
      String activityId,
      String reviewId,
      String email,
      String followUp) {
    super(name, rating, comment, activityId, reviewId, "Private");
    
    this.email = email;
    switch (followUp) {
      case "y":
        this.followUp = true;
        break;
      case "n":
        this.followUp = false;
        break;
      default:
        this.followUp = true;
        break;
    }

    this.resolved = false;
    this.followUpMessage = "";
  }

  public void followUp(String followUpMessage) {
    this.followUpMessage = followUpMessage;
    this.resolved = true;
    this.followUp = true;
  }

  // Getter methods
  public boolean getResolvedStatus() {
    return this.resolved;
  }

  public boolean getFollowUpStatus() {
    return this.followUp;
  }

  public String getFollowUpMessage() {
    return this.followUpMessage;
  }

  public String getEmail() {
    return this.email;
  }
}
