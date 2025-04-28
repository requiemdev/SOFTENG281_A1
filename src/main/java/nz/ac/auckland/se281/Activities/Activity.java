package nz.ac.auckland.se281.Activities;

import nz.ac.auckland.se281.Types;
import nz.ac.auckland.se281.Types.ActivityType;

public class Activity {
  private String activityName;
  private ActivityType type;
  private String operatorId;
  private String activityId;
  private Types.Location location;

  // Initialise class
  public Activity(
      String activityName,
      ActivityType type,
      String operatorId,
      String activityId,
      Types.Location location) {
    this.activityName = activityName;
    this.type = type;
    this.operatorId = operatorId;
    this.activityId = activityId;
    this.location = location;
  }

  // Match activities for the search activities function and return the found activity
  public Activity getActivityMatch(String keyword) {
    keyword = keyword.strip().toLowerCase();
    // Search each field for keyword
    if (this.activityName.toLowerCase().contains(keyword)
        || this.location.toString().toLowerCase().contains(keyword)
        || this.location.getNameEnglish().toLowerCase().contains(keyword)
        || this.location.getNameTeReo().toLowerCase().contains(keyword)
        || this.location.getLocationAbbreviation().toLowerCase().contains(keyword)
        || this.type.toString().toLowerCase().contains(keyword)
        || keyword.equals("*")) {
      return this;
    }
    return null;
  }

  // Find and return the activity with the specific operator
  public Activity getActivityMatchOperatorId(String keyword) {
    keyword = keyword.strip().toLowerCase();
    if (this.operatorId.toLowerCase().contains(keyword)) {
      return this;
    }
    return null;
  }

  // Getter functions

  public String getOperatorId() {
    return this.operatorId;
  }

  public String getName() {
    return this.activityName;
  }

  public ActivityType getType() {
    return this.type;
  }

  public String getActivityId() {
    return this.activityId;
  }

  public Types.Location getLocation() {
    return this.location;
  }
}
