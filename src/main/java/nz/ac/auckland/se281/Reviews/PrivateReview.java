package nz.ac.auckland.se281.Reviews;

public class PrivateReview extends Review {
    
    private String email;
    private boolean followUp;

    public PrivateReview(String name, int rating, String comment, String activityId, String reviewId, String email, String followUp) {
        super(name, rating, comment, activityId, reviewId, "Private");
        this.email = email;

        switch (followUp) {
            case "y":
                this.followUp = true;
                break;
            case "n":
                this.followUp = false;
                break;
            default:
                this.followUp = true;
                break;
        }
    }
    
}
