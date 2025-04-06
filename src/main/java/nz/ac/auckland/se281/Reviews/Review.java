package nz.ac.auckland.se281.Reviews;

public abstract class Review {
    protected String name;
    protected int rating;
    protected String comment;

    public Review(String name, int rating, String comment) {

        // Rating min and max logic
        if (rating < 0) {
            rating = 1;
        } else if (rating > 5) {
            rating = 5;
        }

        this.name = name;
        this.rating = rating;
        this.comment = comment;
    }


    // Getter methods
    public String getName() {
        return name;
    }

    public int getRating() {
        return rating;
    }

    public String getComment() {
        return comment;
    }
    
}
