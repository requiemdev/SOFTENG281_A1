package nz.ac.auckland.se281.Reviews;

public class PrivateReview extends Review {
    
    private String email;
    private boolean followUp;
    private boolean resolved;
    private String followUpMessage;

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

        this.resolved = false;
        this.followUpMessage = "";
    }

    public void followUp(String followUpMessage) {
        this.followUpMessage = followUpMessage;
        this.resolved = true;
    }

    // Getter methods
    public boolean getResolvedStatus() {
        return this.resolved;
    }

    public boolean getFollowUpStatus() {
        return this.followUp;
    }

    public String getFollowUpMessage() {
        return this.followUpMessage;
    }
    
}
