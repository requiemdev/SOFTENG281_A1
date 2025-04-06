package nz.ac.auckland.se281;

import java.util.ArrayList;

public abstract class Storage<T> {
  protected ArrayList<T> database;

  // Create a private ArrayList to store operator data.
  public Storage() {
    database = new ArrayList<T>();
  }

  public void addEntry(T entry) {
    // Add operator logic
    database.add(entry);
  }

  public abstract ArrayList<T> search(String keyword);

  // Retrieve raw database if needed.
  public ArrayList<T> getDatabase() {
    return this.database;
  }
}
