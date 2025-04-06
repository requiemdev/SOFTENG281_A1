package nz.ac.auckland.se281.Operators;

public class Operator {
  // Initialise the Operator class
  private String name;
  private String locationEnglish;
  private String locationTeReo;
  private String locationAbb;
  private int id;
  private String operatorId;

  public Operator(
      String name,
      String locationEnglish,
      String locationTeReo,
      String locationAbb,
      int id,
      String operatorId) {
    this.name = name;
    this.locationEnglish = locationEnglish;
    this.locationTeReo = locationTeReo;
    this.locationAbb = locationAbb;
    this.id = id;
    this.operatorId = operatorId;
  }

  // Individual operator match search to aid searchOperator method
  public Operator getOperatorMatch(String keyword) {
    keyword = keyword.strip().toLowerCase();
    if (this.name.toLowerCase().contains(keyword)
        || this.locationEnglish.toLowerCase().contains(keyword)
        || this.locationTeReo.toLowerCase().contains(keyword)
        || this.locationAbb.toLowerCase().contains(keyword)
        || keyword.equals("*")) {
      return this;
    }
    return null;
  }

  // Methods to retrieve private fields

  public String getName() {
    return this.name;
  }

  public String getOperatorId() {
    return this.operatorId;
  }

  public String getLocationEn() {
    return this.locationEnglish;
  }

  public String getLocationTeReo() {
    return this.locationTeReo;
  }
}
