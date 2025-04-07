package nz.ac.auckland.se281.Activities;

import java.util.ArrayList;

import nz.ac.auckland.se281.Storage;

public class ActivityStorage<T extends Activity> extends Storage<T> {
  public ActivityStorage() {
    super();
  }

  @Override
  public ArrayList<T> search(String keyword) {
    ArrayList<T> results = new ArrayList<>();
    // Search operators with matches
    for (T activity : this.database) {
      if (activity.getActivityMatch(keyword) != null) {
        results.add(activity);
      }
    }
    return results;
  }

  // Specialised operator id search, util function for no clashes
  public ArrayList<T> searchOperatorId(String operatorId) {
    ArrayList<T> results = new ArrayList<>();
    // Search operators with matches
    for (T activity : this.database) {
      if (activity.getActivityMatchOperatorId(operatorId) != null) {
        results.add(activity);
      }
    }
    return results;
  }

  public boolean doesActivityExist(String activityId) {
    for (T activity : this.database) {
      if (activity.getActivityId().equals(activityId)) {
        return true;
      }
    }
    return false;
  }

  public Activity fetchActivityFromId(String activityId) {
    for (T activity : this.database) {
      if (activity.getActivityId().equals(activityId)) {
        return activity;
      }
    }
    return null;
  }

  

}
