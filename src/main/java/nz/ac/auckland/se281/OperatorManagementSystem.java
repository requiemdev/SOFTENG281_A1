package nz.ac.auckland.se281;

import java.util.ArrayList;
import nz.ac.auckland.se281.Types.Location;

public class OperatorManagementSystem {

  private Storage database;

  // Do not change the parameters of the constructor
  public OperatorManagementSystem() {
    // Initialise the database
    this.database = new Storage();
  }

  public void searchOperators(String keyword) {
    ArrayList<Operator> results = this.database.searchOperator(keyword);
    int numResults = results.size();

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

    for (Operator result : results) {
      MessageCli.OPERATOR_ENTRY.printMessage(result.name, result.operatorId, Location.fromString(result.location).getFullName());;
    }
  }

  public void createOperator(String operatorName, String location) {
    // Name too short
    if (operatorName.length() < 3) {
      MessageCli.OPERATOR_NOT_CREATED_INVALID_OPERATOR_NAME.printMessage(operatorName);
    }

    if (Location.fromString(location) == null) {
      // Invalid location
      MessageCli.OPERATOR_NOT_CREATED_INVALID_LOCATION.printMessage(location);
    } else {
      // Valid input
      StringBuilder operatorInitials;
      int id;
      String operatorId;

      // String builder to create the operator initials
      operatorInitials = new StringBuilder();
      for (String word : operatorName.split(" ")) {
        operatorInitials.append(word.charAt(0));
      }

      // Create operator id
      id = this.database.searchOperator(location).size() + 1;
      operatorId =
          String.format(
              "%s-%s-%03d",
              operatorInitials, Location.fromString(location).getLocationAbbreviation(), id);

      // Create operator and add to database
      Operator newOperator = new Operator(operatorName, location, id, operatorId);
      this.database.createOperator(newOperator);

      MessageCli.OPERATOR_CREATED.printMessage(
          operatorName, operatorId, Location.fromString(location).getFullName());
    }
  }

  public void viewActivities(String operatorId) {
    // TODO implement
  }

  public void createActivity(String activityName, String activityType, String operatorId) {
    // TODO implement
  }

  public void searchActivities(String keyword) {
    // TODO implement
  }

  public void addPublicReview(String activityId, String[] options) {
    // TODO implement
  }

  public void addPrivateReview(String activityId, String[] options) {
    // TODO implement
  }

  public void addExpertReview(String activityId, String[] options) {
    // TODO implement
  }

  public void displayReviews(String activityId) {
    // TODO implement
  }

  public void endorseReview(String reviewId) {
    // TODO implement
  }

  public void resolveReview(String reviewId, String response) {
    // TODO implement
  }

  public void uploadReviewImage(String reviewId, String imageName) {
    // TODO implement
  }

  public void displayTopActivities() {
    // TODO implement
  }
}
