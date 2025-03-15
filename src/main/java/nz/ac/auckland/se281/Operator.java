package nz.ac.auckland.se281;

public class Operator {
  // Initialise the Operator class
  public String name;
  public String locationEnglish;
  public String locationTeReo;
  public int id;
  public String operatorId;

  public Operator(String name, String locationEnglish, String locationTeReo, int id, String operatorId) {
    this.name = name;
    this.locationEnglish = locationEnglish;
    this.locationTeReo = locationTeReo;
    this.id = id;
    this.operatorId = operatorId;
  }
}
