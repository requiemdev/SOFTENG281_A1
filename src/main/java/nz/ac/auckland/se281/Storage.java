package nz.ac.auckland.se281;

import java.util.ArrayList;

public class Storage {
  private ArrayList<Operator> operators;

  // Create a private ArrayList to store operator data.
  public Storage() {
    operators = new ArrayList<>();
  }

  public void createOperator(Operator operator) {
    // Add operator logic
    operators.add(operator);
  }


  public ArrayList<Operator> searchOperator(String keyword) {
    ArrayList<Operator> results = new ArrayList<Operator>();
    // Search operators with matches
    for (Operator operator : this.operators) {
      if (operator.getOperatorMatch(keyword) != null) {
        results.add(operator);
      }
    }
    return results;
  }


  // Retrieve raw database if needed.
  public ArrayList<Operator> getDatabase() {
    return this.operators;
  }
}
