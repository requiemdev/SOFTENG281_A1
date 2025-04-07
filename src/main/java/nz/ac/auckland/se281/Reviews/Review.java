package nz.ac.auckland.se281.Reviews;


public abstract class Review {
    protected String name;
    protected int rating;
    protected String comment;
    protected String activityId;
    protected String type;

    public Review(String name, int rating, String comment, String activityId, String type) {

        // Rating min and max logic
        if (rating < 0) {
            rating = 1;
        } else if (rating > 5) {
            rating = 5;
        }

        this.name = name;
        this.rating = rating;
        this.comment = comment;
        this.activityId = activityId;
        this.type = type;
    }

    public String getType() {
        return this.type;
    }

    //Match activities with only operator id for util functions
    public Review getReviewFromActivityId(String activityId) {
        activityId = activityId.strip().toLowerCase();
        if (this.activityId.toLowerCase().contains(activityId)) {
        return this;
     }
        return null;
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
