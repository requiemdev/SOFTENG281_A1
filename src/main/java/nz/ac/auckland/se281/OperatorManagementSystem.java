package nz.ac.auckland.se281;

import java.util.ArrayList;
import nz.ac.auckland.se281.Types.Location;

public class OperatorManagementSystem {

  private OperatorStorage<Operator> operatorDatabase;
  private ActivityStorage<Activity> activityoperatorDatabase;

  // Do not change the parameters of the constructor
  public OperatorManagementSystem() {
    // Initialise the operatorDatabase
    this.operatorDatabase = new OperatorStorage<>();
  }

  public void searchOperators(String keyword) {
    keyword = keyword.strip();

    ArrayList<Operator> results = this.operatorDatabase.searchOperator(keyword);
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
        this.operatorDatabase.searchOperator(Location.fromString(location).getNameEnglish());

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
    id = this.operatorDatabase.searchOperator(location).size() + 1;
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
