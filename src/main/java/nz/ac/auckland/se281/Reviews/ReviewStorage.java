package nz.ac.auckland.se281.Reviews;

import java.util.ArrayList;

import nz.ac.auckland.se281.Storage;

public class ReviewStorage<T extends Review> extends Storage<T> {
    public ReviewStorage() {

    }

    @Override
    public ArrayList<T> search(String keyword) {
        throw new UnsupportedOperationException("Unimplemented method 'search'");
    }

    public ArrayList<T> searchActivityId(String activityId) {
        ArrayList<T> results = new ArrayList<>();
        // Search operators with matches
        for (T activity : this.database) {
          if (activity.getReviewFromActivityId(activityId) != null) {
            results.add(activity);
          }
        }
        return results;
      }
    
}
