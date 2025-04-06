package nz.ac.auckland.se281;


import nz.ac.auckland.se281.Types.ActivityType;

public class Activity {
  private String activityName;
  private ActivityType type;
  private String operatorId;
  public String activityId;
  public Types.Location location;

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

  public Activity getActivityMatch(String keyword) {
    keyword = keyword.strip().toLowerCase();
    if (this.operatorId.toLowerCase().contains(keyword)
        || this.activityName.toLowerCase().contains(keyword)
        || this.location.toString().toLowerCase().contains(keyword)
        || this.type.toString().toLowerCase().contains(keyword)
        || keyword.equals("*")) {
      return this;
    }
    return null;
  }

  public Activity getActivityMatchOperatorId(String keyword) {
    keyword = keyword.strip().toLowerCase();
    if (this.operatorId.toLowerCase().contains(keyword)) {
      return this;
    }
    return null;
  }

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
