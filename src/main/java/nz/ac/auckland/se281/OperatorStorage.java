package nz.ac.auckland.se281;

import java.util.ArrayList;

public class OperatorStorage<T extends Operator> extends Storage<T> {
  public OperatorStorage() {
    super();
  }

  @Override
  public ArrayList<T> search(String keyword) {
    ArrayList<T> results = new ArrayList<>();
    // Search operators with matches
    for (T operator : this.database) {
      if (operator.getOperatorMatch(keyword) != null) {
        results.add(operator);
      }
    }
    return results;
  }

  public boolean operatorIdExists(String operatorId) {
    for (T operator : this.database) {
      if (operator.getOperatorId().equals(operatorId)) {
        return true;
      }
    }
    return false;
  }

  public Operator fetchOperatorFromId(String operatorId) {
    for (T operator : this.database) {
      if (operator.getOperatorId().equals(operatorId)) {
        return operator;
      }
    }
    return null;
  }
 }
