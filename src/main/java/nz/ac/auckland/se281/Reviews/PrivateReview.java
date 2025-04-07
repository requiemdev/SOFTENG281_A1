package nz.ac.auckland.se281.Reviews;

public class PrivateReview extends Review {
    
    private String email;

    public PrivateReview(String name, int rating, String comment, String activityId, String email) {
        super(name, rating, comment, activityId, "Private");
        this.email = email;
    }
    
}
