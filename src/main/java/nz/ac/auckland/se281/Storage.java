package nz.ac.auckland.se281;

import java.util.ArrayList;

import nz.ac.auckland.se281.Types.Location;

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

    // Add each matching entry to result arraylist
    for (Operator operator : operators) {
      if (operator.name.equals(keyword) || operator.location.equals(keyword) || "*".equals(keyword)) {
        results.add(operator);
      }
    }
    return results;
  }
}
