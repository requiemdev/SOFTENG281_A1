package nz.ac.auckland.se281;

import java.util.ArrayList;

public class Storage<T> {
  protected ArrayList<T> database;

  // Create a private ArrayList to store operator data.
  public Storage() {
    database = new ArrayList<T>();
  }

  public void addEntry(T entry) {
    // Add operator logic
    database.add(entry);
    
  }

  // Retrieve raw database if needed.
  public ArrayList<T> getDatabase() {
    return this.database;
  }
}
