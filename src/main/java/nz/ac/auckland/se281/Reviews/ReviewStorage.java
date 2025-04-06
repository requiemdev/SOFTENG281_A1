package nz.ac.auckland.se281.Reviews;

import java.util.ArrayList;

import nz.ac.auckland.se281.Storage;

public class ReviewStorage<T extends Review> extends Storage<T> {
    public ReviewStorage() {

    }

    @Override
    public ArrayList<T> search(String keyword) {
        throw new UnsupportedOperationException("Unimplemented method 'search'");
    }
    
}
