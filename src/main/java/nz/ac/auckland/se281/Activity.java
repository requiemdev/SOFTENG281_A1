package nz.ac.auckland.se281;

import nz.ac.auckland.se281.Types.ActivityType;

public class Activity {
    private String activityName;
    private ActivityType type;
    private String operatorId;
    public String activityId;

    public Activity(String activityName, ActivityType type, String operatorId, String activityId) {
        this.activityName = activityName;
        this.type = type;
        this.operatorId = operatorId;
        this.activityId = activityId;
    }

    public Activity getActivityMatch(String keyword) {
        keyword = keyword.strip().toLowerCase();
        if (this.operatorId.toLowerCase().contains(keyword)
            || keyword.equals("*")) {
          return this;
        }
        return null;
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
}
