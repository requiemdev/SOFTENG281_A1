package nz.ac.auckland.se281.Reviews;

import java.util.ArrayList;

import nz.ac.auckland.se281.Storage;
import nz.ac.auckland.se281.Types.Location;

public class ReviewStorage<T extends Review> extends Storage<T> {
    public ReviewStorage() {

    }

    @Override
    public ArrayList<T> search(String keyword) {
      return new ArrayList<>();
    }

    // Specialised activity id search, util function for no clashes
  public ArrayList<T> searchActivityId(String activityId) {
    ArrayList<T> results = new ArrayList<>();
    // Search operators with matches
    for (T review : this.database) {
      if (review.getReviewFromActivityId(activityId) != null) {
        results.add(review);
      }
    }
    return results;
  }

  public boolean doesReviewExist(String reviewId) {
    for (Review review : this.database) {
      if (review.getReviewId().equals(reviewId)) {
        return true;
      }
    }
    return false;
  }

  public Review getReviewFromId(String reviewId) {
    for (Review review : this.database) {
      if (review.getReviewId().equals(reviewId)) {
        return review;
      }
    }
    return null;
  }


    public ArrayList<T> searchReviewId(String reviewId) {
        ArrayList<T> results = new ArrayList<>();
        // Search operators with matches
        for (T review : this.database) {
          if (review.getReviewFromActivityId(reviewId) != null) {
            results.add(review);
          }
        }
        return results;
    }

    public ArrayList<T> getDatabase() {
      return this.database;
    }
    
}
