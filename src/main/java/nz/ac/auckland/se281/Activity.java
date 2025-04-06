package nz.ac.auckland.se281;

import nz.ac.auckland.se281.Types.ActivityType;

public class Activity {
    private String activityName;
    private ActivityType type;
    private String operatorId;

    public Activity(String activityName, ActivityType type, String operatorId) {
        this.activityName = activityName;
        this.type = type;
        this.operatorId = operatorId;
    }

    public Activity getActivityMatch(String keyword) {
        keyword = keyword.strip().toLowerCase();
        if (this.operatorId.toLowerCase().contains(keyword)
            || keyword.equals("*")) {
          return this;
        }
        return null;
      }
    
}
