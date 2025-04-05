package nz.ac.auckland.se281;

import java.util.ArrayList;

public class OperatorStorage<T> extends Storage<T>{
    public OperatorStorage() {
        super();
    }

    public ArrayList<Operator> searchOperator(String keyword) {
    ArrayList<Operator> results = new ArrayList<Operator>();
    // Search operators with matches
    for (Object obj : this.database) {
      Operator operator = (Operator) obj;
      if (operator.getOperatorMatch(keyword) != null) {
        results.add(operator);
      }
    }
    return results;
  }
  
}
