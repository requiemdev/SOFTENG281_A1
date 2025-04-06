package nz.ac.auckland.se281;

import java.util.ArrayList;

public class ActivityStorage<T extends Activity> extends Storage<T> {
  public ActivityStorage() {
    super();
  }

  @Override
  public ArrayList<T> search(String keyword) {
    return new ArrayList<>();
  }
}
