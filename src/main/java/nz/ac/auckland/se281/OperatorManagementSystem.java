package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.HashMap;
import nz.ac.auckland.se281.Activities.Activity;
import nz.ac.auckland.se281.Activities.ActivityStorage;
import nz.ac.auckland.se281.Operators.Operator;
import nz.ac.auckland.se281.Operators.OperatorStorage;
import nz.ac.auckland.se281.Reviews.ExpertReview;
import nz.ac.auckland.se281.Reviews.PrivateReview;
import nz.ac.auckland.se281.Reviews.PublicReview;
import nz.ac.auckland.se281.Reviews.Review;
import nz.ac.auckland.se281.Reviews.ReviewStorage;
import nz.ac.auckland.se281.Types.ActivityType;
import nz.ac.auckland.se281.Types.Location;

public class OperatorManagementSystem<T extends Review> {

  private OperatorStorage<Operator> operatorDatabase;
  private ActivityStorage<Activity> activityDatabase;
  private ReviewStorage<Review> reviewDatabase;

  // Do not change the parameters of the constructor
  public OperatorManagementSystem() {
    // Initialise the operatorDatabase
    this.operatorDatabase = new OperatorStorage<>();
    this.activityDatabase = new ActivityStorage<>();
    this.reviewDatabase = new ReviewStorage<>();
  }

  public void searchOperators(String keyword) {
    keyword = keyword.strip();

    ArrayList<Operator> results = this.operatorDatabase.search(keyword);
    int numResults = results.size();

    // Logic for outputting number of results found
    switch (numResults) {
      case 0:
        System.out.println("There are no matching operators found.");
        return;
      case 1:
        MessageCli.OPERATORS_FOUND.printMessage("is", "1", "", ":");
        break;
      default:
        MessageCli.OPERATORS_FOUND.printMessage("are", String.valueOf(numResults), "s", ":");
        break;
    }

    // Printing each successful result entry
    for (Operator result : results) {
      MessageCli.OPERATOR_ENTRY.printMessage(
          result.getName(),
          result.getOperatorId(),
          Location.fromString(result.getLocationEn()).getFullName());
      ;
    }
  }

  public void createOperator(String operatorName, String location) {
    operatorName = operatorName.strip();
    // Name too short
    if (operatorName.length() < 3) {
      MessageCli.OPERATOR_NOT_CREATED_INVALID_OPERATOR_NAME.printMessage(operatorName);
      return;
    }

    if (Location.fromString(location) == null) {
      // Invalid location
      MessageCli.OPERATOR_NOT_CREATED_INVALID_LOCATION.printMessage(location);
      return;
    }

    // Search the operatorDatabase for location, and if there is an entry with same name, reject
    ArrayList<Operator> duplicateEntry =
        this.operatorDatabase.search(Location.fromString(location).getNameEnglish());

    for (Operator entry : duplicateEntry) {
      if (entry.getName().equals(operatorName)) {
        MessageCli.OPERATOR_NOT_CREATED_ALREADY_EXISTS_SAME_LOCATION.printMessage(
            operatorName, Location.fromString(location).getFullName());
        return;
      }
    }

    // Valid input
    StringBuilder operatorInitials;
    int id;
    String operatorId;

    // String builder to create the operator initials
    operatorInitials = new StringBuilder();
    for (String word : operatorName.split(" ")) {
      operatorInitials.append(word.substring(0, 1).toUpperCase());
    }

    // Create operator id
    id = this.operatorDatabase.search(location).size() + 1;
    operatorId =
        String.format(
            "%s-%s-%03d",
            operatorInitials, Location.fromString(location).getLocationAbbreviation(), id);

    // Create operator and add to operatorDatabase
    Operator newOperator =
        new Operator(
            operatorName,
            Location.fromString(location).getNameEnglish(),
            Location.fromString(location).getNameTeReo(),
            Location.fromString(location).getLocationAbbreviation(),
            id,
            operatorId);
    this.operatorDatabase.addEntry(newOperator);

    MessageCli.OPERATOR_CREATED.printMessage(
        operatorName, operatorId, Location.fromString(location).getFullName());
  }

  public void viewActivities(String operatorId) {
    operatorId = operatorId.strip();

    // Check if the operator id exists
    if (this.operatorDatabase.operatorIdExists(operatorId) == false) {
      MessageCli.OPERATOR_NOT_FOUND.printMessage(operatorId);
      return;
    }

    ArrayList<Activity> activities = this.activityDatabase.searchOperatorId(operatorId);
    int numResults = activities.size();

    // Logic for outputting number of results found
    switch (numResults) {
      case 0:
        System.out.println("There are no matching activities found.");
        return;
      case 1:
        MessageCli.ACTIVITIES_FOUND.printMessage("is", "1", "y", ":");
        break;
      default:
        MessageCli.ACTIVITIES_FOUND.printMessage("are", String.valueOf(numResults), "ies", ":");
        break;
    }

    // Iterate through found activities and print
    for (Activity activity : activities) {
      MessageCli.ACTIVITY_ENTRY.printMessage(
          activity.getName(),
          activity.getActivityId(),
          activity.getType().toString(),
          operatorDatabase.fetchOperatorFromId(operatorId).getName());
    }
  }

  public void createActivity(String activityName, String activityType, String operatorId) {

    activityName = activityName.strip();
    // Check for length issue
    if (activityName.length() < 3) {
      MessageCli.ACTIVITY_NOT_CREATED_INVALID_ACTIVITY_NAME.printMessage(activityName);
      return;
    }

    // Check if the operator id exists
    if (this.operatorDatabase.operatorIdExists(operatorId) == false) {
      MessageCli.ACTIVITY_NOT_CREATED_INVALID_OPERATOR_ID.printMessage(operatorId);
      return;
    }

    // Fetch the current operator for creating activity
    Operator currentOperator = this.operatorDatabase.fetchOperatorFromId(operatorId);

    ActivityType type = Types.ActivityType.fromString(activityType.toLowerCase());

    String activityId =
        String.format(
            "%s-%03d", operatorId, (this.activityDatabase.searchOperatorId(operatorId).size() + 1));

    // Create entry
    this.activityDatabase.addEntry(
        new Activity(
            activityName,
            type,
            operatorId,
            activityId,
            Location.fromString(currentOperator.getLocationEn())));
    MessageCli.ACTIVITY_CREATED.printMessage(
        activityName, activityId, type.toString(), currentOperator.getName());
  }

  public void searchActivities(String keyword) {
    keyword = keyword.strip();

    ArrayList<Activity> activities = this.activityDatabase.search(keyword);
    if (activities.isEmpty()) {
      System.out.println("There are no matching activities found.");
    }
    int numResults = activities.size();

    // Logic for outputting number of results found
    switch (numResults) {
      case 0:
        System.out.println("There are no matching activities found.");
        return;
      case 1:
        MessageCli.ACTIVITIES_FOUND.printMessage("is", "1", "y", ":");
        break;
      default:
        MessageCli.ACTIVITIES_FOUND.printMessage("are", String.valueOf(numResults), "ies", ":");
        break;
    }

    // Print each found activity
    for (Activity activity : activities) {
      MessageCli.ACTIVITY_ENTRY.printMessage(
          activity.getName(),
          activity.getActivityId(),
          activity.getType().toString(),
          operatorDatabase.fetchOperatorFromId(activity.getOperatorId()).getName());
    }
  }

  public void addPublicReview(String activityId, String[] options) {
    // Find if activityId exists first
    if (this.activityDatabase.doesActivityExist(activityId) == false) {
      MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.printMessage(activityId);
      return;
    }

    Activity currentActivity = this.activityDatabase.fetchActivityFromId(activityId);
    String reviewId =
        String.format(
            "%s-R%d", activityId, (this.reviewDatabase.searchActivityId(activityId).size() + 1));

    this.reviewDatabase.addEntry(
        new PublicReview(
            options[0],
            Integer.parseInt(options[2]),
            options[3],
            activityId,
            reviewId,
            options[1]));
    MessageCli.REVIEW_ADDED.printMessage("Public", reviewId, currentActivity.getName());
  }

  public void addPrivateReview(String activityId, String[] options) {
    // Find if activityId exists first
    if (this.activityDatabase.doesActivityExist(activityId) == false) {
      MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.printMessage(activityId);
      return;
    }

    Activity currentActivity = this.activityDatabase.fetchActivityFromId(activityId);

    String reviewId =
        String.format(
            "%s-R%d", activityId, (this.reviewDatabase.searchActivityId(activityId).size() + 1));

    this.reviewDatabase.addEntry(
        new PrivateReview(
            options[0],
            Integer.parseInt(options[2]),
            options[3],
            activityId,
            reviewId,
            options[1],
            options[4]));
    MessageCli.REVIEW_ADDED.printMessage("Private", reviewId, currentActivity.getName());
  }

  public void addExpertReview(String activityId, String[] options) {
    // Find if activityId exists first
    if (this.activityDatabase.doesActivityExist(activityId) == false) {
      MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.printMessage(activityId);
      return;
    }

    Activity currentActivity = this.activityDatabase.fetchActivityFromId(activityId);

    String reviewId =
        String.format(
            "%s-R%d", activityId, (this.reviewDatabase.searchActivityId(activityId).size() + 1));

    this.reviewDatabase.addEntry(
        new ExpertReview(
            options[0],
            Integer.parseInt(options[1]),
            options[2],
            activityId,
            reviewId,
            options[3]));
    MessageCli.REVIEW_ADDED.printMessage("Expert", reviewId, currentActivity.getName());
  }

  public void displayReviews(String activityId) {
    // Find if activityId exists first
    if (this.activityDatabase.doesActivityExist(activityId) == false) {
      MessageCli.ACTIVITY_NOT_FOUND.printMessage(activityId);
      return;
    }

    ArrayList<Review> reviews = this.reviewDatabase.searchActivityId(activityId);
    int numResults = reviews.size();

    String activityName = this.activityDatabase.fetchActivityFromId(activityId).getName();
    // Logic for outputting number of results found
    switch (numResults) {
      case 0:
        System.out.println("There are no reviews for activity '" + activityName + "'.");
        return;
      case 1:
        MessageCli.REVIEWS_FOUND.printMessage("is", "1", "", activityName);
        break;
      default:
        MessageCli.REVIEWS_FOUND.printMessage("are", String.valueOf(numResults), "s", activityName);
        break;
    }

    // Iterate through found reviews and print
    for (Review review : reviews) {

      switch (review.getType()) {
        case "Public":
          MessageCli.REVIEW_ENTRY_HEADER.printMessage(
              String.valueOf(review.getRating()),
              "5",
              "Public",
              review.getReviewId(),
              review.getName());
          System.out.println(String.format("\"%s\"", review.getComment()));

          if (((PublicReview) review).getEndorsedStatus()) {
            System.out.println("Endorsed by admin.");
          }

          break;
        case "Private":
          MessageCli.REVIEW_ENTRY_HEADER.printMessage(
              String.valueOf(review.getRating()),
              "5",
              "Private",
              review.getReviewId(),
              review.getName());
          System.out.println(String.format("\"%s\"", review.getComment()));

          // Cast private review class onto the review, to access the functions
          if (((PrivateReview) review).getFollowUpStatus() == false) {
            System.out.println("Resolved: \"-\"");
            break;
          }

          if ((((PrivateReview) review).getFollowUpStatus() == true)
              && (((PrivateReview) review).getResolvedStatus() == false)) {
            System.out.println(
                "Need to email '" + ((PrivateReview) review).getEmail() + "' for follow-up.");
            break;
          }

          System.out.println(
              String.format("Resolved: \"%s\"", ((PrivateReview) review).getFollowUpMessage()));

          break;
        case "Expert":
          MessageCli.REVIEW_ENTRY_HEADER.printMessage(
              String.valueOf(review.getRating()),
              "5",
              "Expert",
              review.getReviewId(),
              review.getName());
          System.out.println(String.format("\"%s\"", review.getComment()));

          if (((ExpertReview) review).getRecommendation()) {
            System.out.println("Recommended by experts.");
          }

          if (((ExpertReview) review).hasImage()) {
            MessageCli.REVIEW_ENTRY_IMAGES.printMessage(((ExpertReview) review).getImage());
          }
          break;
      }
    }
  }

  public void endorseReview(String reviewId) {
    // Check if the review exists
    if (this.reviewDatabase.doesReviewExist(reviewId) == false) {
      MessageCli.REVIEW_NOT_FOUND.printMessage(reviewId);
      return;
    }

    Review currentReview = this.reviewDatabase.getReviewFromId(reviewId);

    // Check if the review type is public, reject if not
    if (!currentReview.getType().equals("Public")) {
      MessageCli.REVIEW_NOT_ENDORSED.printMessage(reviewId);
      return;
    }

    // Cast and set endorsement if valid
    ((PublicReview) currentReview).setEndorsed();
    MessageCli.REVIEW_ENDORSED.printMessage(reviewId);
  }

  public void resolveReview(String reviewId, String response) {
    // Check if review exists
    if (this.reviewDatabase.doesReviewExist(reviewId) == false) {
      MessageCli.REVIEW_NOT_FOUND.printMessage(reviewId);
      return;
    }

    Review currentReview = this.reviewDatabase.getReviewFromId(reviewId);
    // Check if review is private, reject if not
    if (!currentReview.getType().equals("Private")) {
      MessageCli.REVIEW_NOT_RESOLVED.printMessage(reviewId);
      return;
    }

    // Do not resolve if follow up not required
    // if (((PrivateReview) currentReview).getFollowUpStatus() == false) {
    //   System.out.println(
    //       String.format("Review not resolved: '%s' is not requested for a follow up.",
    // reviewId));
    //   return;
    // }

    ((PrivateReview) currentReview).followUp(response);
    MessageCli.REVIEW_RESOLVED.printMessage(reviewId);
  }

  public void uploadReviewImage(String reviewId, String imageName) {
    // Check if review exists
    if (this.reviewDatabase.doesReviewExist(reviewId) == false) {
      MessageCli.REVIEW_NOT_FOUND.printMessage(reviewId);
      return;
    }

    Review currentReview = this.reviewDatabase.getReviewFromId(reviewId);
    // Reject if its not expert review
    if (!currentReview.getType().equals("Expert")) {
      MessageCli.REVIEW_IMAGE_NOT_ADDED_NOT_EXPERT.printMessage(reviewId);
      return;
    }

    ((ExpertReview) currentReview).uploadImage(imageName);
    MessageCli.REVIEW_IMAGE_ADDED.printMessage(imageName, reviewId);
  }

  public void displayTopActivities() {
    // Iterate through all the locations
    for (Location location : Location.values()) {
      boolean isEmpty = true;
      String topName = null;
      float topAverage = 0;

      // Hashmap to store each activity, and an integer array to store total and count
      HashMap<String, int[]> reviewMap = new HashMap<>();
      for (Review review : this.reviewDatabase.getDatabase()) {
        if (review.getType().equals("Private")) {
          continue;
        }
        Activity activity = this.activityDatabase.fetchActivityFromId(review.getActivityId());
        if (activity.getLocation() == location) {
          isEmpty = false;
          String activityName = activity.getName();
          // Create a key-value pair for the activity if it doesn't already exist
          reviewMap.putIfAbsent(activityName, new int[2]);

          // Value[0] stores the total rating, value[1] stores count
          reviewMap.get(activityName)[0] += review.getRating();
          reviewMap.get(activityName)[1]++;
        }
      }

      // Iterate through the hashmap, finding the activity with the largest average
      for (String key : reviewMap.keySet()) {
        float average = (float) (reviewMap.get(key)[0] / reviewMap.get(key)[1]);

        if (average > topAverage) {
          topAverage = average;
          topName = key;
        }
      }

      // If there are no entries, return no reviews message
      if (isEmpty) {
        MessageCli.NO_REVIEWED_ACTIVITIES.printMessage(location.toString());
        continue;
      }

      // Print the top activity with the highest average rating
      MessageCli.TOP_ACTIVITY.printMessage(
          location.toString(), topName, String.format("%.1f", topAverage));
    }
  }
}
